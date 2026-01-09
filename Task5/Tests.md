| Название теста                        | Тип           | Компоненты                              | Предусловия                                                                     |
|---------------------------------------|---------------|----------------------------------------|---------------------------------------------------------------------------------|
| Успешный платеж                       | End-to-End    | payment-service, Zeebe, BPMN процесс   | Новый платеж с достаточными средствами, антифрод проверка проходит              |
| Платеж отклонен антифродом            | End-to-End    | payment-service, Zeebe, BPMN процесс   | Новый платеж с подозрительной активностью, антифрод проверка возвращает REJECT  |
| Ручная проверка платежа               | End-to-End    | payment-service, Zeebe, BPMN процесс   | Новый платеж, ручная проверка                                                   |
| Ручная проверка платежа. Таймаут      | End-to-End    | payment-service, Zeebe, BPMN процесс   | Новый платеж, таймаут ручной проверки                                           |
| Отказ Zeebe или недоступность         | End-to-End    | payment-service, Zeebe                 | Zeebe недоступен. Service должен корректно логировать ошибку и завершить работу |
| Компенсация при отказе                | Integration   | payment-service, Zeebe, BPMN процесс   | Платеж отклонен после дебета. вызывается RefundFunds                            |
| Компенсация при ручной отмене         | Integration   | payment-service, Zeebe, BPMN процесс   | Платеж в ручной проверке. вызывается ReleaseFunds                               |
| Уведомление клиента о успешной оплате | Integration   | payment-service, Notification service  | Платеж прошёл полностью, вызывается NotificationSuccess                         |
| Уведомление клиента о неудаче         | Integration   | payment-service, Notification service  | Платеж отклонён                                                                 |
| Генерация SecurityEvent               | Integration   | payment-service, Zeebe, BPMN процесс   | Cобытие безопасности                                                            |
