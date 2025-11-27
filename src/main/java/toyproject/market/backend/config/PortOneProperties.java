package toyproject.market.backend.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;


@Data
@Component
@ConfigurationProperties(prefix = "portone.api")
public class PortOneProperties {

    private String apiSecret;
    private String baseUrl;
    private String storeId;

}
