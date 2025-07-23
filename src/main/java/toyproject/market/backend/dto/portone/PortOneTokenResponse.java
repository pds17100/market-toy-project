package toyproject.market.backend.dto.portone;

import lombok.Data;

@Data
public class PortOneTokenResponse {
    private int code;
    private String message;
    private TokenResponse response;

    @Data
    public static class TokenResponse {
        private String accessToken;
        private long now;
        private long expireAt;
    }
}
