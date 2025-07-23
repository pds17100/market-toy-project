package toyproject.market.backend.dto.payment;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PaymentInfoResponse {
    private String impUid;
    private String merchantUid;
    private int amount;
    private String status; // paid, ready 등
    private String payMethod;
    private LocalDateTime paidAt;
    private String name;

}
