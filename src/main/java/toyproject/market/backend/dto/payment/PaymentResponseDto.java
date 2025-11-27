package toyproject.market.backend.dto.payment;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import toyproject.market.backend.domain.PaymentStatus;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponseDto {
    private Long id;
    private String impUid;
    private String merchantUid;
    private int amount;
    private String payMethod;
    private PaymentStatus status;
    private LocalDateTime paidAt;
}
