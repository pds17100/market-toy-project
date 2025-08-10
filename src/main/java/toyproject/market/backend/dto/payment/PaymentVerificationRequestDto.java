package toyproject.market.backend.dto.payment;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class PaymentVerificationRequestDto {
    private String impUid;
    private String merchantUid;
    private int amount;
    private Long orderId;
}
