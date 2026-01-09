package yandex.practicum.config;

import io.camunda.zeebe.client.ZeebeClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CamundaConfig {
    public static final String ZEEBE_GATEWAY_KEY = "ZEEBE_GATEWAY";
    public static final String ZEEBE_DEFAULT_GATEWAY = "zeebe:26500";

    @Bean(destroyMethod = "close")
    public ZeebeClient zeebeClient() {
        return ZeebeClient.newClientBuilder()
                .gatewayAddress(System.getenv().getOrDefault(ZEEBE_GATEWAY_KEY, ZEEBE_DEFAULT_GATEWAY))
                .usePlaintext()
                .build();
    }
}
