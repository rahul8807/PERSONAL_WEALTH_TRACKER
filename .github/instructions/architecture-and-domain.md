# Architecture and Domain

## Project Structure
Use standard layered architecture:

```text
src/
  main/java/com/finance/tracker/
    controller/      # REST controllers (@RestController)
    service/         # Business logic (@Service)
    repository/      # JPA repositories (@Repository)
    model/entity/    # JPA entities (@Entity)
    model/dto/       # Request/Response DTOs
    mapper/          # Entity <-> DTO mappers
    exception/       # Custom exceptions + GlobalExceptionHandler
    config/          # Security, CORS, Swagger, Azure configs
    util/            # Utility/helper classes
    health/          # Custom HealthIndicator implementations

k8s/
    deployment.yaml
    service.yaml
    hpa.yaml
    pdb.yaml
    configmap.yaml
    secretproviderclass.yaml
```

## Domain Model
Core entities and key fields:

- User: id, email, passwordHash, fullName, azureOid, createdAt, isDeleted
- Account: id, userId, name, type (CHECKING/SAVINGS/CREDIT/INVESTMENT), balance, currency, createdAt, isDeleted
- Transaction: id, accountId, categoryId, amount, type (INCOME/EXPENSE/TRANSFER), description, transactionDate, createdAt, isDeleted
- Category: id, userId, name, type (INCOME/EXPENSE), color, icon, isDefault, isDeleted
- Budget: id, userId, categoryId, limitAmount, period (MONTHLY/WEEKLY/YEARLY), startDate, endDate, isDeleted
- RecurringTransaction: id, accountId, categoryId, amount, frequency, nextOccurrence, isActive, isDeleted
