package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.domain.*;
import toyproject.market.backend.dto.payment.PaymentInfoResponse;
import toyproject.market.backend.dto.portone.PortOnePaymentResponse;
import toyproject.market.backend.external.portone.PortOneApiClient;
import toyproject.market.backend.repository.CartRepository;
import toyproject.market.backend.repository.MemberRepository;
import toyproject.market.backend.repository.OrderRepository;
import toyproject.market.backend.repository.PaymentRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PaymentService {

    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;
    private final MemberRepository memberRepository;
    private final CartRepository cartRepository;
    private final PortOneApiClient portOneApiClient;

    @Transactional
    public void completePayment(String impUid, String merchantUid) {
        // 1. PortOne에서 결제 정보 조회
        PaymentInfoResponse paymentInfo = portOneApiClient.getPaymentInfo(impUid);

        // 2. 주문 정보 조회
        Order order = orderRepository.findByMerchantUid(merchantUid)
                .orElseThrow(() -> new IllegalArgumentException("주문을 찾을 수 없습니다."));

        // 3. 결제 금액과 주문 금액 비교
        if (paymentInfo.getAmount() != order.getTotalPrice()) {
            throw new IllegalStateException("결제 금액이 주문 금액과 일치하지 않습니다.");
        }

        // 4. Payment 엔티티 저장
        Payment payment = Payment.create(order, paymentInfo);
        paymentRepository.save(payment);

        // 5. 주문 상태 변경
        order.completePayment();
    }

    /**
     *  장바구니 기반 결제
     */
/*    @Transactional
    public void completeCartPayment(String impUid, String merchantUid, String email) {
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("회원을 찾을 수 없습니다."));

        // 장바구니 조회
        Cart cart = cartRepository.findByMember(member)
                .orElseThrow(() -> new IllegalStateException("장바구니가 없습니다."));
        List<CartItem> cartItems = cart.getCartItems();

        // 주문 생성
        Order order = Order.createOrderFromCart(member, cartItems);
        order.setMerchantUid(merchantUid);
        orderRepository.save(order);

        // 결제 정보 조회
        PortOnePaymentResponse paymentResponse = portOneApiClient.getPaymentByImpUid(impUid);

        if (paymentResponse.getResponse().getAmount() != order.getTotalPrice()) {
            throw new IllegalStateException("결제 금액 불일치");
        }

        // Payment 저장
        Payment payment = Payment.create(order, paymentResponse.toDto());
        paymentRepository.save(payment);

        // 장바구니 비우기
        cart.getCartItems().clear();
    }*/


}
