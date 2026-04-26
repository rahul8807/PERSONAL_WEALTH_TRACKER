# Observability and Logging

## Azure Monitor and Application Insights
- Configure using `APPLICATIONINSIGHTS_CONNECTION_STRING` from Key Vault secret `finance-tracker-{env}-appinsights-key`.
- Never hardcode instrumentation key or connection string.

## Instrumentation
- Auto-instrument HTTP, SQL, and dependency calls via App Insights Java agent.
- Add business telemetry (without exposing sensitive data):
  - Transaction created (use amount range bucket, not exact amount)
  - Budget limit exceeded
  - Login success/failure (never password or token)
  - Account balance threshold crossed
- Correlate telemetry by internal `userId` (not email/PII).
- Set cloud role name: `finance-tracker-backend`.
- Set cloud role instance from `${HOSTNAME}`.

## Custom Metrics (Micrometer)
- Expose metrics with Actuator + Micrometer:
  - `finance.transactions.created.count` tagged by `type`
  - `finance.budget.utilization.percent` tagged by `categoryId`
  - `finance.account.balance` gauge tagged by `accountType`
- Export to Azure Monitor with Micrometer OTLP + Azure Monitor OTel exporter.

## Structured Logging (Azure Log Analytics)
- Use JSON logs via Logback + `logstash-logback-encoder`.
- Include fields in every log:
  - `timestamp`, `level`, `traceId`, `spanId`
  - `userId` (when available), `requestId`
  - `service=finance-tracker-backend`
  - `environment=${SPRING_PROFILES_ACTIVE}`
  - `pod=${HOSTNAME}`
- AKS stdout is collected by Container Insights; do not use file appenders in production.

## Log Levels
- INFO: request received, transaction created, auth success
- WARN: budget threshold exceeded, retry, slow query (>500ms)
- ERROR: auth failure, DB failure, Key Vault unavailable
- Avoid DEBUG in production (`isDebugEnabled()` checks)

## Sensitive Logging Rules
- Never log passwords, tokens, Key Vault secret values, full card numbers.
- Never log exact account balances at INFO (use buckets).
- Always mask emails, IBAN, and phone numbers.
- Do not log full exception stack traces at WARN; use full stack traces at ERROR only.

## Correlation
- Propagate `X-Request-ID` and `X-Correlation-ID` across internal calls.
- Use MDC in request filter:

```java
MDC.put("requestId", requestId);
MDC.put("userId", currentUserId);
```

- Clear MDC in `try/finally` inside `OncePerRequestFilter`.
