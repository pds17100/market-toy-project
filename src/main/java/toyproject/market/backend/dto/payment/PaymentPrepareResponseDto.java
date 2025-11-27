package toyproject.market.backend.dto.payment;

import lombok.Data;

@Data
public class PaymentPrepareResponseDto {
    private String merchantUid;  // 주문번호
    private int totalAmount;     // 총 결제 금액
    private String orderName;    // 주문명
    private String buyerName;    // 구매자명
    private String buyerEmail;   // 구매자 이메일

    public PaymentPrepareResponseDto(String merchantUid, int totalAmount, String orderName, String buyerName, String buyerEmail) {
        this.merchantUid = merchantUid;
        this.totalAmount = totalAmount;
        this.orderName = orderName;
        this.buyerName = buyerName;
        this.buyerEmail = buyerEmail;
    }

}
