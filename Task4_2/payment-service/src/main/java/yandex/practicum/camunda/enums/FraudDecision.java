package yandex.practicum.camunda.enums;

public enum FraudDecision {
    FRAUD_APPROVE,
    FRAUD_REJECT,
    WAIT_FRAUD_DECISION;

    public static FraudDecision randomDecision() {
        return values()[(int) (Math.random() * values().length)];
    }
}
