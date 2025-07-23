package toyproject.market.backend.dto.payment;

import lombok.Data;

@Data
public class PaymentCompleteRequestDto {

    private String impUid;
    private String merchantUid;
}
