| Исходное состояние     | Переходное состояние        | Событие              |
|------------------------|-----------------------------|----------------------|
| -                      | PAYMENT_CREATED             | CREATE_PAYMENT       |
| PAYMENT_CREATED        | FUNDS_RESERVED              | RESERVE_FUNDS        |
| FUNDS_RESERVED         | FRAUD_CHECK_STARTED         | START_FRAUD_CHECK    |
| FRAUD_CHECK_STARTED    | WAITING_FRAUD_DECISION      | WAIT_FRAUD_DECISION  |
| FRAUD_CHECK_STARTED    | FRAUD_APPROVED              | FRAUD_APPROVE        |
| FRAUD_CHECK_STARTED    | FRAUD_REJECTED              | FRAUD_REJECT         |
| WAITING_FRAUD_DECISION | FRAUD_APPROVED              | FRAUD_APPROVE        |
| WAITING_FRAUD_DECISION | FRAUD_REJECTED              | FRAUD_REJECT         |
| WAITING_FRAUD_DECISION | FRAUD_APPROVED              | FRAUD_TIMEOUT        |
| FRAUD_REJECTED         | FUNDS_RELEASED              | RELEASE_FUNDS        |
| FUNDS_RELEASED         | CANCELLED                   | NOTIFICATION_FAILURE |
| FRAUD_APPROVED         | FUNDS_DEBITED               | DEBIT_FUNDS          |
| FUNDS_DEBITED          | MERCHANT_PAID               | TRANSFER_TO_MERCHANT |
| MERCHANT_PAID          | PAYMENT_CONFIRMED           | CONFIRM_PAYMENT      |
| PAYMENT_CONFIRMED      | COMPLETED                   | NOTIFICATION_SUCCESS |
| FUNDS_DEBITED          | REFUNDED                    | REFUND_FUNDS         |
| FRAUD_REJECTED         | SECURITY_LOGGED             | SECURITY_EVENT       |
| COMPLETED              | COMPLETED                   | SECURITY_EVENT       |
