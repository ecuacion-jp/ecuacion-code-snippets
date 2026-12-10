# ecuacion-validation-spring-boot-starter-order-rest

A REST API of orders, with a nested object and a list of order lines, validated by
`@LessThanOrEqualTo` and `@NotEmptyWhen` of `ecuacion-lib-validation`,
with `ecuacion-validation-spring-boot-starter`.

Download the code and execute `mvn spring-boot:run`. Then post the invalid order in `order.json`:

```sh
curl -s -X POST http://localhost:8080/orders -H "Content-Type: application/json" \
  -H "Accept-Language: en" --data @order.json
```

Change it to `-H "Accept-Language: fr"` or `-H "Accept-Language: ja"` to see the messages in French or Japanese.

Post it to `/orders/via-service` to see the errors of the validation in the service
(`ConstraintViolationException`, whose messages are built by `ExceptionUtil`).
