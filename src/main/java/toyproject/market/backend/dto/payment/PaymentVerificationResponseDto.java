package toyproject.market.backend.dto.payment;

import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import toyproject.market.backend.domain.Order;
import toyproject.market.backend.domain.Payment;

@Data
@Builder
public class PaymentVerificationResponseDto {
    private boolean success;
    private String message;
    private String orderId;
    private PaymentInfo paymentInfo;

    public static PaymentVerificationResponseDto success(Payment payment, Order order) {
        return PaymentVerificationResponseDto.builder()
                .success(true)
                .message("결제가 성공적으로 완료되었습니다.")
                .orderId(order.getId().toString())
                .paymentInfo(PaymentInfo.from(payment))
                .build();
    }

    public static PaymentVerificationResponseDto failure(String message) {
        return PaymentVerificationResponseDto.builder()
                .success(false)
                .message(message)
                .build();
    }

}
