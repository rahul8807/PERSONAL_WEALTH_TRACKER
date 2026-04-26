# Personal Wealth Tracker - Account Management Implementation

## Overview
This implementation provides a complete financial account management system for the Personal Finance Tracker, a Spring Boot 3.x application. Users can create, retrieve, update, and manage multiple types of accounts (BANK, CREDIT_CARD, WALLET, INVESTMENT).

## Architecture Layers

### 1. **Entity Layer** (`model/entity/`)
- **User.java**: User account entity with authentication credentials
- **Account.java**: Financial account entity with soft-delete support
- **AccountType.java**: Enum for account types

### 2. **DTO Layer** (`model/dto/`)
- **CreateAccountRequest**: Request DTO for account creation with validation
- **UpdateAccountRequest**: Request DTO for partial account updates
- **AccountResponse**: Response DTO mapping Account entity
- **ApiResponse<T>**: Generic API response wrapper for all endpoints

### 3. **Repository Layer** (`repository/`)
- **AccountRepository**: JPA repository with user-scoped queries
  - `findByUserIdAndIsDeletedFalse()`: Retrieve user accounts
  - `findByIdAndUserIdAndIsDeletedFalse()`: Ownership validation
  - `existsByUserIdAndNameAndIsDeletedFalse()`: Duplicate detection
- **UserRepository**: User query repository

### 4. **Service Layer** (`service/`)
- **AccountService**: Business logic with:
  - Ownership checks for all account-scoped operations
  - Soft-delete enforcement via @Where clause
  - Duplicate account name validation per user
  - Transaction management with @Transactional

### 5. **Mapper Layer** (`mapper/`)
- **AccountMapper** (MapStruct): 
  - Entity ↔ DTO transformation
  - Null-safe partial updates
  - No entity leakage to API boundary

### 6. **Controller Layer** (`controller/`)
- **AccountController**: REST endpoints
  - `POST /api/v1/accounts`: Create account
  - `GET /api/v1/accounts`: List accounts (paginated)
  - `GET /api/v1/accounts/{id}`: Get account by ID
  - `PUT /api/v1/accounts/{id}`: Update account

### 7. **Exception Handling** (`exception/`)
- **GlobalExceptionHandler**: Centralized error handling
  - 400: Validation errors
  - 404: Resource not found
  - 409: Duplicate resource
  - 500: Internal server errors

### 8. **Security** (`security/`)
- **UserPrincipal**: Authentication principal with user context
- Controller authorization checks using `@AuthenticationPrincipal`

## Database Schema

### users table
```sql
CREATE TABLE users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  email VARCHAR(255) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  first_name VARCHAR(100),
  last_name VARCHAR(100),
  roles VARCHAR(255) DEFAULT 'ROLE_USER',
  is_active BOOLEAN DEFAULT TRUE,
  is_deleted BOOLEAN DEFAULT FALSE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

### accounts table
```sql
CREATE TABLE accounts (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  name VARCHAR(100) NOT NULL,
  type ENUM('BANK', 'CREDIT_CARD', 'WALLET', 'INVESTMENT') NOT NULL,
  currency VARCHAR(3) NOT NULL DEFAULT 'USD',
  current_balance DECIMAL(19, 2) NOT NULL DEFAULT 0.00,
  is_active BOOLEAN NOT NULL DEFAULT TRUE,
  is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE RESTRICT,
  UNIQUE KEY uk_user_account_name (user_id, name)
);
```

## API Endpoints

### Create Account
```http
POST /api/v1/accounts
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json

{
  "name": "My Checking Account",
  "type": "BANK",
  "currency": "USD",
  "currentBalance": 1000.00,
  "isActive": true
}

Response: 201 Created
{
  "success": true,
  "data": {
    "id": 10,
    "userId": 1,
    "name": "My Checking Account",
    "type": "BANK",
    "currency": "USD",
    "currentBalance": 1000.00,
    "isActive": true,
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:30:00"
  },
  "message": "Account created successfully"
}
```

### List Accounts
```http
GET /api/v1/accounts?page=0&size=20&sort=createdAt,desc
Authorization: Bearer <JWT_TOKEN>

Response: 200 OK
{
  "success": true,
  "data": {
    "content": [...],
    "pageable": {...},
    "totalElements": 5,
    "totalPages": 1,
    "size": 20,
    "number": 0
  },
  "message": "Accounts retrieved successfully"
}
```

### Get Account by ID
```http
GET /api/v1/accounts/{id}
Authorization: Bearer <JWT_TOKEN>

Response: 200 OK
{
  "success": true,
  "data": {...},
  "message": "Account retrieved successfully"
}
```

### Update Account
```http
PUT /api/v1/accounts/{id}
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json

{
  "name": "Updated Account Name",
  "currentBalance": 2000.00
}

Response: 200 OK
{
  "success": true,
  "data": {...},
  "message": "Account updated successfully"
}
```

## Security Model

### Authorization
- **Authentication**: JWT Bearer token in Authorization header
- **Authorization**: Service-layer ownership checks
  - All account operations validate `userId` matches authenticated principal
  - Cross-user access attempts return 404 (not 403 to prevent account enumeration)

### Data Protection
- **Soft Delete**: `@Where(clause = "is_deleted = false")` enforces soft-delete
- **Immutable Fields**: `userId`, `type` cannot be updated
- **Financial Precision**: `BigDecimal` for balance (DECIMAL(19,2) in DB)

## Testing

### Unit Tests
- **AccountServiceTest**: Business logic testing with Mockito
  - 10+ test methods covering happy paths and error cases
  - Ownership validation, duplicate detection, transaction behavior

- **AccountRepositoryTest**: @ DataJpaTest integration testing
  - Soft-delete enforcement
  - Query ownership checks
  - Pagination behavior

### Controller Tests
- **AccountControllerTest**: @WebMvcTest with MockMvc
  - 201 Created on successful account creation
  - 401 Unauthorized for unauthenticated requests
  - 400 Bad Request for validation failures
  - 404 Not Found for cross-user access or missing accounts
  - 200 OK for successful operations

### Running Tests
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=AccountServiceTest

# Run with coverage
mvn test jacoco:report
```

## Key Design Decisions

### 1. **Constructor Injection Only**
```java
public AccountService(AccountRepository accountRepository, AccountMapper accountMapper) {
    this.accountRepository = accountRepository;
    this.accountMapper = accountMapper;
}
```
- Mandatory dependencies explicit in constructor
- Immutable service instances
- Easier to test with mock dependencies

### 2. **DTO Boundary**
- Controllers return `ResponseEntity<ApiResponse<AccountResponse>>`, never `Account` entity
- MapStruct mapper handles transformations
- Decouples API contract from persistence layer

### 3. **Ownership Checks in Service**
- Database queries filter by `userId` and `isDeletedFalse`
- Repository methods enforce ownership at query level
- Controller validates `UserPrincipal` exists

### 4. **Soft Delete with @Where**
```java
@Entity
@Where(clause = "is_deleted = false")
public class Account { ... }
```
- All JPA queries automatically exclude deleted records
- No need for manual `and is_deleted = false` in service logic
- Rollback-safe: deleted data can be recovered

### 5. **Pagination with Spring Data**
```java
Page<Account> findByUserIdAndIsDeletedFalse(Long userId, Pageable pageable);
```
- Efficient large dataset handling
- Configurable sorting (default: createdAt DESC)
- Type-safe with Spring Data abstractions

## Validation

### Bean Validation Annotations
- Account name: `@NotBlank`, `@Size(1, 100)`
- Currency: `@Size(3, 3)` (ISO 4217)
- Balance: `@DecimalMin/Max`, no negative limits (supports credit accounts)
- Type and isActive: `@NotNull`

### Database Constraints
- UNIQUE: `(user_id, name)` prevents duplicate account names per user
- FOREIGN KEY: `RESTRICT` on user deletion prevents orphaned accounts
- NOT NULL: Enforce non-nullable columns at DB level

## Dependencies

### Core
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Security
- Hibernate ORM 6.x
- MySQL Connector Java 8.0.33

### Data Mapping
- MapStruct 1.5.5

### Database
- Flyway (versioned migrations)
- MySQL 8.0+

### Testing
- JUnit 5
- Mockito 5.x
- Spring Boot Test
- H2 (in-memory test DB)

### Azure Integration (Future)
- Azure Identity v2
- Azure Key Vault Secrets v2
- Micrometer Tracing + OpenTelemetry

## Running the Application

### Prerequisites
- Java 17+
- MySQL 8.0+
- Maven 3.8+

### Steps
```bash
# 1. Clone repository
git clone <repo-url>
cd personal-wealth-tracker

# 2. Configure MySQL
# Update src/main/resources/application.properties with DB credentials

# 3. Build
mvn clean install

# 4. Run
mvn spring-boot:run

# 5. Application starts on http://localhost:8080
```

### Docker
```dockerfile
FROM openjdk:17-slim
COPY target/personal-wealth-tracker-1.0.0-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

```bash
docker build -t personal-wealth-tracker:1.0 .
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/personal_wealth_tracker \
  personal-wealth-tracker:1.0
```

## Error Handling

### Common Status Codes
| Code | Scenario | Example |
|------|----------|---------|
| 201 | Account created | POST /accounts success |
| 400 | Validation failed | Missing required fields, invalid currency |
| 401 | Unauthenticated | Missing JWT token |
| 404 | Not found or denied | Account not found, cross-user access |
| 409 | Duplicate account name | Create with existing name |
| 500 | Server error | Unexpected exception |

### Error Response Format
```json
{
  "success": false,
  "data": null,
  "message": "Validation failed",
  "details": [
    "name: Account name must be between 1 and 100 characters",
    "currency: Currency code must be exactly 3 characters (ISO 4217)"
  ],
  "timestamp": "2024-01-15T10:35:22.123Z"
}
```

## Future Enhancements

1. **Transactions**: TransactionService to record account debits/credits
2. **Reconciliation**: Automatic balance validation against external sources
3. **Soft Delete Recovery**: Undelete endpoint for recoverable accounts
4. **Account Linking**: Connect accounts across different banks
5. **Real-time Sync**: WebSocket updates for multi-user dashboards
6. **Azure Key Vault**: Secrets management for JWT signing keys, DB passwords
7. **Observability**: Structured logging, metrics, distributed traces
8. **Rate Limiting**: Throttle API endpoints by user/IP

## References

- [Spring Boot 3.x Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [MapStruct Documentation](https://mapstruct.org/)
- [JUnit 5 Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Mockito Framework](https://javadoc.io/doc/org.mockito/mockito-core/)
