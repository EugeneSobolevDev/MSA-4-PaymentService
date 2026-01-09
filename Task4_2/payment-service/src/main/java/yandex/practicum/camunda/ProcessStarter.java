package yandex.practicum.camunda;

import io.camunda.zeebe.client.ZeebeClient;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@RequiredArgsConstructor
@Component
public class ProcessStarter {
    private final ZeebeClient client;

    @PostConstruct
    public void startProcess() throws InterruptedException {
        Thread.sleep(7000);
        log.info("Starting payment process");
        var instance = client.newCreateInstanceCommand()
                .bpmnProcessId("PaymentProcess")
                .latestVersion()
                .variables(Map.of(
                        "orderId", "ORD-" + System.currentTimeMillis(),
                        "amount", 1000
                ))
                .send()
                .join();

        log.info("Process started: {}", instance.getProcessInstanceKey());
    }
}
