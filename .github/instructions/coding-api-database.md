# Coding, API, and Database

## Coding Conventions

### General
- Always use constructor injection, never field injection.
- Never expose JPA entities directly from controllers; always use DTOs.
- Use `ResponseEntity<ApiResponse<T>>` as the standard controller return type.
- Service methods should throw custom exceptions instead of returning null.
- Use `@Transactional` on service methods that write to the database.
- Handle empty `Optional` explicitly.

### Naming
- DTOs: `CreateTransactionRequest`, `TransactionResponse`, `UpdateBudgetRequest`
- Mappers: `TransactionMapper`, `UserMapper`
- Services: `TransactionService`, `AccountService`
- Repositories: `TransactionRepository`, `UserRepository`
- Exceptions: `ResourceNotFoundException`, `InsufficientFundsException`

## REST API Design
- Base path: `/api/v1`
- Resource examples: `/api/v1/accounts`, `/api/v1/transactions`, `/api/v1/budgets`
- Use standard HTTP verbs: GET, POST, PUT, PATCH, DELETE
- Paginate list endpoints with Spring `Pageable` (`page`, `size`, `sort`)
- Return consistent JSON envelope:

```json
{
  "success": true,
  "data": {},
  "message": "Operation successful",
  "timestamp": "2024-01-01T00:00:00Z"
}
```

- API versioning: breaking changes go in `/api/v2`; additive optional fields can remain in v1.

## Database Rules
- Define relationships with appropriate cascades; do not use `CascadeType.ALL` blindly.
- Use `@CreationTimestamp` and `@UpdateTimestamp` for audit fields.
- Put Flyway scripts in `resources/db/migration/` with names like `V1__create_users_table.sql`.
- Add indexes on foreign keys and common query columns (`userId`, `transactionDate`).
- Soft delete with `isDeleted` + `@Where(clause="is_deleted=false")`.
- Do not use `SELECT *` in native queries.

## Testing
- Unit test service methods with Mockito.
- Integration test repository custom queries with `@DataJpaTest`.
- Controller tests with `@WebMvcTest` + MockMvc.
- Cover happy paths and error paths for each endpoint.
- Use test names: `methodName_stateUnderTest_expectedBehavior`.
- Use `*IT.java` or `*IntegrationTest.java` naming for integration tests so CI auto-detects and runs them.
- For QA automation, keep Postman assets under `qa/postman/`:
  - `finance-tracker.postman_collection.json`
  - `finance-tracker.postman_environment.json` (optional)
- For Java-based QA suites, use `*E2E*.java`, `*Qa*.java`, or `*Regression*.java` naming so scheduled QA workflows can discover them.

## Avoid
- Do not generate field injection.
- Do not return JPA entities from controllers.
- Do not skip null/empty checks around `Optional`.
- Do not hardcode credentials, secrets, or DB URLs.
- Do not bypass service layer from controllers.
