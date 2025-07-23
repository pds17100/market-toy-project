package toyproject.market.backend.external.portone;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import toyproject.market.backend.config.PortOneProperties;
import toyproject.market.backend.dto.payment.PaymentInfoResponse;
import toyproject.market.backend.dto.portone.PortOnePaymentResponse;
import toyproject.market.backend.dto.portone.PortOneTokenResponse;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class PortOneApiClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private final PortOneProperties portOneProperties;

    public PaymentInfoResponse getPaymentInfo(String impUid) {
        // 1. 토큰 발급
        String token = getAccessToken();

        // 2. 결제 정보 요청
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);
        String url = "https://api.iamport.kr/payments/" + impUid;

        ResponseEntity<PortOnePaymentResponse> response = restTemplate.exchange(
                url, HttpMethod.GET, entity, PortOnePaymentResponse.class
        );

        return response.getBody().getResponse();
    }

    private String getAccessToken() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, String> body = Map.of(
                "imp_key", portOneProperties.getApiKey(),
                "imp_secret", portOneProperties.getApiSecret()
        );

        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

        ResponseEntity<PortOneTokenResponse> response = restTemplate.postForEntity(
                "https://api.iamport.kr/users/getToken", request, PortOneTokenResponse.class
        );

        PortOneTokenResponse tokenResponse = response.getBody();
        if (tokenResponse == null || tokenResponse.getResponse() == null) {
            throw new IllegalStateException("토큰을 발급받을 수 없습니다.");
        }

        return tokenResponse.getResponse().getAccessToken();

    }



}

