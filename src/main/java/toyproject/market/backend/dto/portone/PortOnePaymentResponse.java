package toyproject.market.backend.dto.portone;

import lombok.Data;

@Data
public class PortOnePaymentResponse {
    private int code;
    private String message;
    private Response response;

    @Data
    public static class Response {
        private String imp_uid;
        private String merchant_uid;
        private String pay_method;
        private int amount;
        private String status;  // ready, paid, failed, cancelled
        private Long paid_at;
        private String buyer_name;
        private String buyer_email;
    }
}
