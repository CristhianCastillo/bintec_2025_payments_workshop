package co.com.bank.reactive.websocketserver.config;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Configuration
@ConfigurationProperties(prefix = "entry-point.websocketserver")
public class SocketWebServerConfig {
    private String chatPath;
    private String paymentInitPath;
    private String paymentResultPath;
}
