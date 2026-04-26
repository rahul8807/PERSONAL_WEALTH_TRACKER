# Copilot Instructions - Personal Finance Tracker

Use this file as the entrypoint. Detailed guidance is split into focused files under `.github/instructions/`.

## Load Order
1. `dependency-standards.md`
2. `architecture-and-domain.md`
3. `coding-api-database.md`
4. `security-and-auth.md`
5. `azure-runtime-and-deployment.md`
6. `observability-and-logging.md`

## Core Rules (Always Apply)
- Java 17 + Spring Boot 3.x + Maven.
- Use constructor injection only.
- Never return JPA entities from controllers; use DTOs.
- Standard controller return type: `ResponseEntity<ApiResponse<T>>`.
- Use service layer for business logic; controllers should not call repositories directly.
- Use Azure SDK v2 (`com.azure.*`) only; never use `com.microsoft.azure`.
- Use Micrometer Tracing + OpenTelemetry bridge; do not use Spring Cloud Sleuth.
- Keep all secrets in Azure Key Vault; never hardcode secrets or credentials.
- Do not use deprecated Spring Security APIs (for example `WebSecurityConfigurerAdapter`).

## File Index
- [Dependency Standards](./instructions/dependency-standards.md)
- [Architecture and Domain](./instructions/architecture-and-domain.md)
- [Coding, API, and Database](./instructions/coding-api-database.md)
- [Security and Auth](./instructions/security-and-auth.md)
- [Azure Runtime and Deployment](./instructions/azure-runtime-and-deployment.md)
- [Observability and Logging](./instructions/observability-and-logging.md)
