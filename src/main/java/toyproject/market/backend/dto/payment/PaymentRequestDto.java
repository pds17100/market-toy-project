package toyproject.market.backend.dto.payment;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequestDto {
    private String impUid;       // 포트원 결제 고유번호
    private String merchantUid;  // 주문번호
    private int amount;          // 결제 금액
    private String payMethod;    // 결제수단

}
