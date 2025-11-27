package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;
import toyproject.market.backend.domain.*;
import toyproject.market.backend.dto.payment.*;
import toyproject.market.backend.dto.portone.PortOnePaymentResponse;
import toyproject.market.backend.dto.portone.TokenRequest;
import toyproject.market.backend.dto.portone.TokenResponse;
import toyproject.market.backend.repository.CartItemRepository;
import toyproject.market.backend.repository.MemberRepository;
import toyproject.market.backend.repository.OrderRepository;
import toyproject.market.backend.repository.PaymentRepository;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final CartItemRepository cartItemRepository;
    private final MemberRepository memberRepository;
    private final OrderRepository orderRepository;
    private final WebClient.Builder webClientBuilder;


    @Value("${portone.api.base-url}")
    private String portoneBaseUrl;

    @Value("${portone.api.store-id}")
    private String portoneStoreId;

    @Value("${portone.api.api-secret}")
    private String portoneApiSecret;



    /**
     * 결제 준비 - 주문번호 생성 및 결제 정보 반환
     */
    public PaymentPrepareResponseDto preparePayment(String email, PaymentPrepareRequestDto request) {
        // 1.회원 조회
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("회원을 찾을 수 없습니다."));

        // 2.장바구니 항목 조회
        List<CartItem> cartItems = cartItemRepository.findAllById(request.getCartItemIds());

        if (cartItems.isEmpty()) {
            throw new IllegalArgumentException("장바구니 항목이 없습니다.");
        }

        // 3.총 금액 계산 (할인 적용된 가격)
        int totalAmount = cartItems.stream()
                .mapToInt(cartItem -> {
                    Item item = cartItem.getItem();
                    int effectivePrice = item.getEffectivePrice();
                    return effectivePrice * cartItem.getQuantity();
                })
                .sum();

        // 4.재고 확인
        for (CartItem cartItem : cartItems) {
            Item item = cartItem.getItem();
            if (item.getStockQuantity() < cartItem.getQuantity()) {
                throw new IllegalStateException(item.getName() + " 상품의 재고가 부족합니다.");
            }
        }

        // 5.주문번호 생성 (고유성 보장)
        String merchantUid = generateMerchantUid();

        // 6.Payment 엔티티 생성 (결제 대기 상태)
        Payment payment = Payment.createPrepare(merchantUid, totalAmount);
        paymentRepository.save(payment);

        log.info("결제 준비 완료 - merchantUid: {}, amount: {}, member: {}", merchantUid, totalAmount, member.getEmail());


        // 7.주문명 생성
        String orderName = createOrderName(cartItems);

        return new PaymentPrepareResponseDto(
                merchantUid,
                totalAmount,
                orderName,
                member.getName(),
                member.getEmail()
        );
    }

    /**
     * 결제 검증 및 주문 생성
     */
    public PaymentVerifyResponseDto verifyAndCompletePayment(String email, PaymentVerifyRequestDto request) {
        // 1.회원 조회
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("회원을 찾을 수 없습니다."));

        // 2.저장된 결제 정보 조회
        Payment payment = paymentRepository.findByMerchantUid(request.getMerchantUid())
                .orElseThrow(() -> new IllegalArgumentException("결제 정보를 찾을 수 없습니다."));

        // 3.PortOne API로 결제 정보 조회
        PortOnePaymentResponse portOneResponse = getPaymentFromPortOne(request.getImpUid());

        if (portOneResponse.getCode() != 0) {
            log.error("PortOne API 오류: {}", portOneResponse.getMessage());
            payment.fail("PortOne API 오류");
            return new PaymentVerifyResponseDto(false, "결제 정보 조회 실패");
        }

        PortOnePaymentResponse.Response paymentInfo = portOneResponse.getResponse();

        // merchantUid 일치 확인 (위변조 방지)
        if (!payment.getMerchantUid().equals(paymentInfo.getMerchant_uid())) {
            log.error("주문번호 불일치 - DB: {}, PortOne: {}",
                    payment.getMerchantUid(), paymentInfo.getMerchant_uid());
            payment.fail("주문번호 불일치");
            return new PaymentVerifyResponseDto(false, "주문번호가 일치하지 않습니다.");
        }

        // 결제 금액 검증
        if (paymentInfo.getAmount() != payment.getAmount()) {
            log.error("결제 금액 불일치 - 요청: {}, 실제: {}", payment.getAmount(), paymentInfo.getAmount());
            payment.fail("결제 금액 불일치");
            return new PaymentVerifyResponseDto(false, "결제 금액이 일치하지 않습니다.");
        }

        // 결제 상태 확인
        if (!"paid".equals(paymentInfo.getStatus())) {
            log.error("결제 미완료 상태: {}", paymentInfo.getStatus());
            payment.fail("결제 미완료");
            return new PaymentVerifyResponseDto(false, "결제가 완료되지 않았습니다.");
        }

        // 결제 완료 처리
        payment.complete(request.getImpUid(), paymentInfo.getPay_method());

        // 주문 생성
        Order order = createOrder(member, payment);
        payment.setOrder(order);

        return new PaymentVerifyResponseDto(true, "결제가 완료되었습니다.", order.getId());
    }

    /**
     * PortOne API로 결제 정보 조회
     */
    private PortOnePaymentResponse getPaymentFromPortOne(String impUid) {
        WebClient webClient = WebClient.builder().build();

        return webClient.get()
                .uri(portoneBaseUrl + "/payments/" + impUid)
                .header("Authorization", "PortOne " + portoneApiSecret)
                .retrieve()
                .bodyToMono(PortOnePaymentResponse.class)
                .block();
    }

    /**
     * PortOne 액세스 토큰 발급
     */
/*    private String getPortOneAccessToken() {
        WebClient webClient = webClientBuilder.build();

        var response = webClient.post()
                .uri("https://api.portone.io/login/api-key")
                .bodyValue(new TokenRequest(portoneApiKey, portoneApiSecret))
                .retrieve()
                .bodyToMono(TokenResponse.class)
                .block();

        if (response == null || response.getAccessToken() == null) {
            throw new RuntimeException("PortOne 액세스 토큰 발급 실패");
        }

        return response.getAccessToken();
    }*/

    /**
     * 주문 생성
     */
    private Order createOrder(Member member, Payment payment) {
        // Payment의 merchantUid로 장바구니 항목 조회
        // (실제로는 preparePayment에서 장바구니 항목 ID를 별도로 저장해야 함)
        // 여기서는 간단히 회원의 모든 장바구니 항목으로 처리
        List<CartItem> cartItems = cartItemRepository.findByCartMember(member);

        Order order = new Order(member);

        for (CartItem cartItem : cartItems) {
            Item item = cartItem.getItem();
            int price = item.getEffectivePrice();
            int count = cartItem.getQuantity();

            // 재고 감소
            item.removeStock(count);

            // 주문 항목 생성
            OrderItem orderItem = OrderItem.createOrderItem(item, price, count);
            order.addOrderItem(orderItem);
        }

        // 주문 저장
        orderRepository.save(order);

        // 장바구니 비우기
        cartItemRepository.deleteAll(cartItems);

        return order;
    }

    /**
     * 주문번호 생성
     */
    private String generateMerchantUid() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String uuid = UUID.randomUUID().toString().substring(0, 8);
        return "ORDER-" + timestamp + "-" + uuid;
    }

    /**
     * 주문명 생성
     */
    private String createOrderName(List<CartItem> cartItems) {
        if (cartItems.isEmpty()) {
            return "상품";
        }

        String firstName = cartItems.get(0).getItem().getName();
        int totalCount = cartItems.size();

        if (totalCount == 1) {
            return firstName;
        } else {
            return firstName + " 외 " + (totalCount - 1) + "건";
        }
    }



}
