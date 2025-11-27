package toyproject.market.backend.dto.payment;

import lombok.Data;

@Data
public class PaymentVerifyRequestDto {
    private String impUid;       // PortOne 결제 고유번호
    private String merchantUid;  // 주문번호
    private int amount;          // 결제 금액

}
