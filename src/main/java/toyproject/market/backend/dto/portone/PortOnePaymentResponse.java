package toyproject.market.backend.dto.portone;

import lombok.Data;
import toyproject.market.backend.dto.payment.PaymentInfoResponse;

@Data
public class PortOnePaymentResponse {
    private int code;
    private String message;
    private PaymentInfoResponse response;  // 내부 결제 정보 응답
}
