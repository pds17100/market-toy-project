package toyproject.market.backend.dto.portone;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TokenRequest {
    private String apiKey;
    private String apiSecret;

}
