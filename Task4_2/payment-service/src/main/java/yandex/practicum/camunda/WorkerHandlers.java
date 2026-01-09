package yandex.practicum.camunda;

import io.camunda.zeebe.client.ZeebeClient;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import yandex.practicum.camunda.enums.FraudDecision;

import static yandex.practicum.camunda.enums.JobTypes.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class WorkerHandlers {
    private final ZeebeClient client;

    @PostConstruct
    public void registerWorkers() {

        client.newWorker()
                .jobType(CREATE_PAYMENT.name())
                .handler((jobClient, job) -> {
                    log.info("Payment created for order: {}", job.getVariables());
                    jobClient.newCompleteCommand(job.getKey()).send().join();
                })
                .open();

        client.newWorker()
                .jobType(RESERVE_FUNDS.name())
                .handler((jobClient, job) -> {
                    log.info("Funds reserved for order: {}", job.getVariables());
                    jobClient.newCompleteCommand(job.getKey()).send().join();
                })
                .open();

        client.newWorker()
                .jobType(START_FRAUD_CHECK.name())
                .handler((jobClient, job) -> {
                    log.info("Fraud check started for order: {}", job.getVariables());
                    FraudDecision decision = FraudDecision.randomDecision();
                    log.info("Fraud decision: {}", decision.name());
                    jobClient.newCompleteCommand(job.getKey())
                            .variables("{\"fraudDecision\":\"" + decision.name() + "\"}")
                            .send()
                            .join();
                })
                .open();

        client.newWorker()
                .jobType(DEBIT_FUNDS.name())
                .handler((jobClient, job) -> {
                    log.info("Funds debited");
                    jobClient.newCompleteCommand(job.getKey()).send().join();
                })
                .open();

        client.newWorker()
                .jobType(TRANSFER_TO_MERCHANT.name())
                .handler((jobClient, job) -> {
                    log.info("Funds transferred to merchant");
                    jobClient.newCompleteCommand(job.getKey()).send().join();
                })
                .open();

        client.newWorker()
                .jobType(REFUND_FUNDS.name())
                .handler((jobClient, job) -> {
                    log.info("Funds refunded to customer");
                    jobClient.newCompleteCommand(job.getKey()).send().join();
                })
                .open();

        client.newWorker()
                .jobType(RELEASE_FUNDS.name())
                .handler((jobClient, job) -> {
                    log.info("Reserved funds released");
                    jobClient.newCompleteCommand(job.getKey()).send().join();
                })
                .open();

        client.newWorker()
                .jobType(NOTIFICATION_SUCCESS.name())
                .handler((jobClient, job) -> {
                    log.info("Customer notified of success");
                    jobClient.newCompleteCommand(job.getKey()).send().join();
                })
                .open();

        client.newWorker()
                .jobType(NOTIFICATION_FAILURE.name())
                .handler((jobClient, job) -> {
                    log.info("Customer notified of failure");
                    jobClient.newCompleteCommand(job.getKey()).send().join();
                })
                .open();

        client.newWorker()
                .jobType(SECURITY_EVENT.name())
                .handler((jobClient, job) -> {
                    log.info("Security event created");
                    jobClient.newCompleteCommand(job.getKey()).send().join();
                })
                .open();
    }
}
