package toyproject.market.backend.dto.payment;

import lombok.Builder;
import lombok.Data;
import toyproject.market.backend.domain.Payment;

import java.time.LocalDateTime;

@Data
@Builder
public class PaymentInfo {
    private Long paymentId;
    private String impUid;
    private String merchantUid;
    private int amount;
    private String payMethod;
    private LocalDateTime paidAt;
    private String status;
    private String orderId;

    public static PaymentInfo from(Payment payment) {
        return PaymentInfo.builder()
                .paymentId(payment.getId())
                .impUid(payment.getImpUid())
                .merchantUid(payment.getMerchantUid())
                .amount(payment.getAmount())
                .payMethod(payment.getPayMethod())
                .paidAt(payment.getPaidAt())
                .status("COMPLETED") // 결제 완료 상태
                .orderId(payment.getOrder() != null ? payment.getOrder().getId().toString() : null)
                .build();
    }


}
