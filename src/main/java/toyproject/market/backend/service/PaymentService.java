package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.domain.*;
import toyproject.market.backend.dto.order.OrderItemResponseDto;
import toyproject.market.backend.dto.payment.PaymentInfoResponse;
import toyproject.market.backend.dto.payment.PaymentVerificationRequestDto;
import toyproject.market.backend.dto.payment.PaymentVerificationResponseDto;
import toyproject.market.backend.dto.portone.PortOnePaymentResponse;
import toyproject.market.backend.exception.PaymentVerificationException;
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
    private final PortOneApiClient portOneApiClient;
    private final OrderService orderService;


    public PaymentVerificationResponseDto verifyPayment(PaymentVerificationRequestDto request) {

        try {
            //1. 포트원에서 결제 정보 조회
            PaymentInfoResponse paymentInfo = portOneApiClient.getPaymentInfo(request.getImpUid());

            //2. 결제 정보 검증
            validatePaymentInfo(paymentInfo, request);

            //3. 기존 주문 조회 (CREATED 상태여야 함)
            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> new PaymentVerificationException("주문을 찾을 수 없습니다."));

            if (order.getStatus() != OrderStatus.CREATED) {
                throw new PaymentVerificationException("결제 대기 중인 주문이 아닙니다.");
            }

            //4. 결제 정보 저장
            Payment payment = Payment.create(order, paymentInfo);
            paymentRepository.save(payment);

            //5. 주문에 결제 정보 연결
            orderService.confirmOrder(order.getId());

            //6. 주문에 결제 정보 연결
            order.setPayment(payment);
            orderRepository.save(order);

            return PaymentVerificationResponseDto.success(payment, order);

        } catch (Exception e) {
            throw new PaymentVerificationException("결제 검증 실패: " + e.getMessage());
        }


    }

    private void validatePaymentInfo(PaymentInfoResponse paymentInfo, PaymentVerificationRequestDto request) {    // 결제 상태 확인
        if (!"paid".equals(paymentInfo.getStatus())) {
            throw PaymentVerificationException.paymentNotCompleted();
        }

        // 금액 검증
        if (paymentInfo.getAmount() != request.getAmount()) {
            throw PaymentVerificationException.amountMismatch(
                    request.getAmount(),
                    paymentInfo.getAmount()
            );
        }

        // 주문번호 검증
        if (!paymentInfo.getMerchantUid().equals(request.getMerchantUid())) {
            throw PaymentVerificationException.merchantUidMismatch(
                    request.getMerchantUid(),
                    paymentInfo.getMerchantUid()
            );
        }

        // 중복 결제 확인
        if (paymentRepository.existsByImpUid(paymentInfo.getImpUid())) {
            throw PaymentVerificationException.duplicatePayment(paymentInfo.getImpUid());
        }

    }






/*    @Transactional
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
    }*/



}
