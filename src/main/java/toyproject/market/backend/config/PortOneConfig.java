package toyproject.market.backend.config;

import io.portone.sdk.server.PortOneClient;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Base64;

@Configuration
@RequiredArgsConstructor
public class PortOneConfig {

    private final PortOneProperties portOneProperties;

    @Bean
    public PortOneClient portOneClient() {
        return new PortOneClient(
                portOneProperties.getApiSecret(),
                portOneProperties.getBaseUrl(),
                portOneProperties.getStoreId()
        );
    }

/*    @Bean
    public WebClient portOneWebClient() {
        return WebClient.builder()
                .baseUrl(portOneProperties.getBaseUrl())
                .defaultHeader("Authorization", "Bearer " + portOneProperties.getApiSecret())
                .defaultHeader("Content-Type", "application/json")
                .build();
    }*/

    @Bean
    public WebClient portOneWebClient() {
        return WebClient.builder()
                .baseUrl(portOneProperties.getBaseUrl())
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Basic " +
                        Base64.getEncoder()
                                .encodeToString((portOneProperties.getApiSecret() + ":").getBytes()))
                .build();
    }

}
