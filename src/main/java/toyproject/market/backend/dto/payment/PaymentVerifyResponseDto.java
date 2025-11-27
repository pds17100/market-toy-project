package toyproject.market.backend.dto.payment;

import lombok.Data;

@Data
public class PaymentVerifyResponseDto {
    private boolean success;
    private String message;
    private Long orderId;  // 생성된 주문 ID

    public PaymentVerifyResponseDto(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public PaymentVerifyResponseDto(boolean success, String message, Long orderId) {
        this.success = success;
        this.message = message;
        this.orderId = orderId;
    }

}
