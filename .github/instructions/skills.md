# Skills Guide - Copilot Skills for Personal Finance Tracker

This guide explains how to use Copilot **Skills** to learn best practices, validate designs, and accelerate development. Skills provide guided knowledge transfer, patterns, templates, and validation checklists.

---

## Table of Contents

1. [What Are Skills?](#what-are-skills)
2. [Skills vs Agents](#skills-vs-agents)
3. [How to Invoke Skills](#how-to-invoke-skills)
4. [All Available Skills](#all-available-skills)
5. [Developer-Focused Skills](#developer-focused-skills)
6. [DevOps/SRE Skills](#devopsre-skills)
7. [QA Skills](#qa-skills)
8. [Common Skill Workflows](#common-skill-workflows)
9. [Tips & Best Practices](#tips--best-practices)

---

## What Are Skills?

**Skills** are knowledge packages that provide:
- ✅ Best practices and patterns
- ✅ Step-by-step guidance
- ✅ Checklists and validation criteria
- ✅ Code standards and conventions
- ✅ Architecture recommendations
- ✅ Quality gates and risk assessment

**Skills are NOT code generators** — they teach, guide, and validate your work.

---

## Skills vs Agents

| Aspect | Skills | Agents |
|--------|--------|--------|
| **Purpose** | Knowledge transfer & guidance | Code generation & execution |
| **Output** | Explanations, checklists, patterns | Generated files, plans, reviews |
| **Interaction** | Interactive questions & answers | Autonomous task execution |
| **Learning** | Teaches best practices | Shows working examples |
| **Use Case** | Before coding, designing, planning | During implementation & testing |
| **Example** | "Explain unit testing patterns" | "Write unit tests for this class" |

---

## How to Invoke Skills

### Method 1: Ask Copilot to Use a Skill (Recommended)
```
You: "Use [skill-name] skill to [task/question]"

Examples:
- "Use unit-testing skill to explain how to test TransactionService"
- "Use test-strategy skill to help me plan tests for the new endpoint"
- "Use api-contract-review skill to validate my API design"
- "Use risk-analysis skill to assess the impact of this change"
```

**When to Use**: Learning patterns, getting guidance, validating before action

---

### Method 2: Read Skill File Directly
```
You: "Read .github/skills/[skill-name]/SKILL.md and [your task]"

Examples:
- "Read .github/skills/unit-testing/SKILL.md and help me understand test naming"
- "Read .github/skills/integration-testing/SKILL.md then explain how to test repositories"
```

**When to Use**: Deep learning, reviewing entire skill framework

---

### Method 3: Combine Skills with Agents
```
Step 1: You: "Use test-strategy skill to plan tests for [feature]"
        → Copilot provides test strategy guidance

Step 2: You: "@unit-test-agent, write unit tests for [class] based on: [strategy]"
        → Agent generates tests following the strategy
```

**When to Use**: Complex work requiring planning → execution

---

---

## All Available Skills

### **Development Skills** (8)
- `unit-testing` - JUnit 5 + Mockito patterns
- `integration-testing` - Spring Boot integration tests
- `test-strategy` - Risk-based test planning
- `api-contract-review` - REST API validation
- `coding-api-database` - Spring Boot patterns (see instructions)
- `architecture-and-domain` - Domain modeling (see instructions)
- `risk-analysis` - Risk assessment framework
- `keyvault-secrets-audit` - Secrets compliance

### **DevOps/Operations Skills** (4)
- `devops-observability` - End-to-end monitoring
- `exception-alerting` - Azure Monitor alerting
- `aks-release-gate` - Deployment readiness
- `db-migration-safety` - Flyway safety validation

### **QA/Testing Skills** (1)
- `qa-automation` - Postman/Newman automation

---

---

## Developer-Focused Skills

### 1. **Unit Testing Skill**
📁 Location: `.github/skills/unit-testing/SKILL.md`

**Covers**:
- JUnit 5 annotations (@Test, @BeforeEach, @ParameterizedTest, @RepeatedTest)
- Mockito usage (mock(), verify(), ArgumentCaptor)
- Test naming convention: `test[Method][Scenario][Expected]`
- Edge case identification
- Assertion libraries (AssertJ, Hamcrest)
- Test isolation and independence

**Use This Skill When**:
- Writing unit tests for first time
- Need guidance on mocking strategy
- Want to improve test naming
- Testing business logic with dependencies
- Identifying edge cases to test

**Example Invocation**:
```
You: "Use unit-testing skill to explain how to test ExpenseService 
with mocked repository and validation logic"

Copilot: [Explains]
- Test class structure
- How to mock ExpenseRepository
- Unit test naming for success/failure/edge cases
- Mockito verify() for interaction testing
- Assertion patterns
- Provides code snippets as examples
```

---

### 2. **Integration Testing Skill**
📁 Location: `.github/skills/integration-testing/SKILL.md`

**Covers**:
- `@SpringBootTest` for application context
- Test database setup (H2 in-memory)
- `TestRestTemplate` for HTTP requests
- Repository testing with real DB
- Transaction management in tests
- Test data setup and cleanup
- Assertions for HTTP responses and DB state

**Use This Skill When**:
- Testing full API endpoint-to-database flow
- Need to test repository query logic
- Testing transactional behavior
- Validating error responses
- Setting up test database

**Example Invocation**:
```
You: "Use integration-testing skill to help me test the 
user registration endpoint with database validation"

Copilot: [Provides]
- `@SpringBootTest` setup with properties
- How to initialize test data in @BeforeEach
- TestRestTemplate usage for POST request
- Database state verification
- Transaction rollback verification
- Example test class
```

---

### 3. **Test Strategy Skill**
📁 Location: `.github/skills/test-strategy/SKILL.md`

**Covers**:
- Risk-based test planning
- Test pyramid (unit/integration/e2e distribution)
- Coverage matrix by layer
- Critical path identification
- What to test vs. what to skip
- Test automation vs. manual testing
- Test data strategy

**Use This Skill When**:
- Planning tests for new feature
- Deciding unit vs. integration test split
- Want to optimize test coverage
- Need to prioritize test scenarios
- Assessing testing risk

**Example Invocation**:
```
You: "Use test-strategy skill to plan tests for the bulk expense upload feature
Requirements: file validation, transaction rollback, error handling"

Copilot: [Returns]
- Critical paths to test (happy path, rollback on error, invalid CSV)
- Test layer breakdown: 5 unit tests, 3 integration tests
- What NOT to test (framework code, external service mocks)
- Test data strategy (valid/invalid CSVs, edge cases)
- Estimated coverage: >85%
- Risk assessment (transaction rollback is critical → integration test required)
```

---

### 4. **API Contract Review Skill**
📁 Location: `.github/skills/api-contract-review/SKILL.md`

**Covers**:
- REST API standards (HTTP methods, status codes)
- Request/response format consistency
- Error response structure
- Validation rules and constraints
- Backward compatibility
- Idempotency and side effects
- Documentation requirements

**Use This Skill When**:
- Designing new REST endpoint
- Reviewing existing API design
- Ensuring consistency with other endpoints
- Validating error responses
- Planning API versioning

**Example Invocation**:
```
You: "Use api-contract-review skill to validate this API design:
POST /api/v1/transactions/{id}/split
Request: splitAmount (decimal), fromCategory, toCategory
Response: updated transaction with split details"

Copilot: [Reviews & Provides]
- ✅ Correct HTTP method for action
- ⚠️ Endpoint path should be: POST /api/v1/transactions/split (id in request body)
- ⚠️ Response should include: error details if operation fails
- ⚠️ Define validation: splitAmount must be < original amount
- ✅ Backward compatibility: new endpoint doesn't break existing v1
- Recommendations: add idempotency key for retry safety
```

---

### 5. **Risk Analysis Skill**
📁 Location: `.github/skills/risk-analysis/SKILL.md`

**Covers**:
- Risk scoring framework (High/Medium/Low)
- Impact assessment (scope, users affected)
- Mitigation strategies
- Rollback capability assessment
- Testing requirements based on risk
- Go/no-go decision criteria
- Post-deployment monitoring

**Use This Skill When**:
- Planning major feature or refactor
- Assessing impact before merging
- Deciding on rollout strategy
- Identifying critical testing requirements
- Understanding release risk

**Example Invocation**:
```
You: "Use risk-analysis skill to assess this change:
Refactoring TransactionRepository to use new query builder,
affects 50+ queries across the codebase"

Copilot: [Assessment]
- Risk Level: HIGH
- Impact: 50+ queries could break, 80% of app affected
- Rollback Difficulty: HARD (schema-aware, requires data migration)
- Mitigation:
  1. Comprehensive integration tests (cover all 50 queries)
  2. Feature flag for gradual rollout
  3. Canary deployment to 10% traffic first
  4. Pre-deployment load testing
  5. On-call team standby
- Go/No-Go: Can proceed IF all mitigation steps completed
- Recommended Review: @review-agent before merging
```

---

### 6. **Keyvault Secrets Audit Skill**
📁 Location: `.github/skills/keyvault-secrets-audit/SKILL.md`

**Covers**:
- Azure Key Vault integration
- Secret caching strategy (@PostConstruct)
- Managed Identity authentication
- Secret naming conventions
- Avoiding plaintext leakage
- Logging safety (no secret values)
- Secret rotation planning

**Use This Skill When**:
- Handling sensitive data (API keys, passwords)
- Integrating Key Vault in code
- Auditing security of secret handling
- Planning secret rotation
- Reviewing logs for secret exposure

**Example Invocation**:
```
You: "Use keyvault-secrets-audit skill to review my code for secret handling.
I'm storing database password in Key Vault."

Copilot: [Reviews]
- ✅ Using Azure SDK v2 SecretClient
- ✅ Caching secret at startup via @PostConstruct
- ⚠️ Log message includes secret name but not value (safe)
- ❌ Storing secret in environment variable on pod startup (UNSAFE)
- ❌ Never logged secret value in debug mode
- Recommendation: Use CSI driver or workload identity

[Provides corrected code example]
```

---

---

## DevOps/SRE Skills

### 1. **DevOps Observability Skill**
📁 Location: `.github/skills/devops-observability/SKILL.md`

**Covers**:
- Metrics design (RED: request rate, error rate, latency)
- Structured logging with traceId/spanId
- Distributed tracing with OpenTelemetry
- Dashboard design (operator view, business view)
- SLO/SLI definition
- Alert design and anti-noise patterns

**Use This Skill When**:
- Setting up monitoring for new service
- Designing dashboards
- Planning metrics collection
- Structuring logs for debugging
- Defining SLOs

**Example Invocation**:
```
You: "Use devops-observability skill to design monitoring 
for the expense categorization service"

Copilot: [Provides]
- Key metrics: categorization_request_count, categorization_error_rate, categorization_latency_p99
- Structured logging: traceId, categoryId, userId, latitude, error details
- Traces: capture spans for AI classification, DB query, cache lookup
- Dashboards: request volume, error breakdown by category, latency trend
- SLO: 99% success rate, p99 latency < 500ms
- Alert: Alert if error rate > 5% for 5 minutes
```

---

### 2. **Exception Alerting Skill**
📁 Location: `.github/skills/exception-alerting/SKILL.md`

**Covers**:
- KQL (Kusto Query Language) for Azure Monitor
- Alert rule creation (threshold, dimensions)
- Action groups and escalation
- Alert severity levels (Sev1-Sev4)
- Anti-noise controls (min-occurrence, suppression)
- Runbook linking
- On-call integration

**Use This Skill When**:
- Creating alert rules for new service
- Tuning alert thresholds
- Designing escalation workflow
- Preventing alert fatigue
- Setting up team notifications

**Example Invocation**:
```
You: "Use exception-alerting skill to design alerts for 
the payment processing service"

Copilot: [Provides]
- Alert Rule 1: PaymentProcessor exception spike (>10 per minute)
  KQL: customEvents | where name == "PaymentProcessorException"
  Dimensions: paymentMethod, errorCode
  Severity: Sev1
  Escalation: Page on-call engineer
  Runbook: .github/runbooks/payment-exception.md

- Alert Rule 2: Database timeout errors (>5 in 5 minutes)
  KQL: customMetrics | where error contains "timeout"
  Dimensions: database, query
  Severity: Sev2
  Escalation: Notify DBA channel
  Anti-noise: minimum 5 occurrences before firing
```

---

### 3. **AKS Release Gate Skill**
📁 Location: `.github/skills/aks-release-gate/SKILL.md`

**Covers**:
- Pre-deployment readiness checklist
- Resilience checks (resource limits, health probes)
- Observability readiness (metrics, logs, traces)
- Security validation (RBAC, network policies)
- Performance testing requirements
- Rollback capability assessment

**Use This Skill When**:
- Before deploying to production AKS
- Conducting release review
- Assessing deployment risk
- Creating go/no-go decision

**Example Invocation**:
```
You: "Use aks-release-gate skill to validate if we're ready 
to deploy the new payment service to production AKS"

Copilot: [Checklist]
Readiness Assessment:

✅ Resource Limits: CPU 500m, Memory 512Mi, limits set
✅ Health Probes: readiness /actuator/health/readiness, liveness /actuator/health/liveness
✅ Metrics: payment_request_count, payment_error_rate, payment_latency_p99
✅ Logging: Structured JSON with transactionId, paymentMethod
✅ Traces: End-to-end trace through payment processing
✅ Security: RBAC enforced, network policies in place
⚠️ LoadTest: Passed 1000 req/s, but not tested at peak 50% traffic
❌ Runbook: On-call runbook not yet created

Decision: NO-GO
Blockers:
1. Create on-call runbook for payment failures
2. Run load test at 50% expected peak traffic
3. Review historical incident patterns

Once resolved → Can proceed with production deployment
```

---

### 4. **Database Migration Safety Skill**
📁 Location: `.github/skills/db-migration-safety/SKILL.md`

**Covers**:
- Flyway migration best practices
- Backward compatibility (rolling deployment)
- Rollback capability
- Data validation strategies
- Performance impact assessment
- Schema versioning
- Zero-downtime migration patterns

**Use This Skill When**:
- Creating database migration scripts
- Testing migration rollback
- Planning gradual schema changes
- Assessing migration risk
- Designing zero-downtime deploys

**Example Invocation**:
```
You: "Use db-migration-safety skill to validate my migration 
that adds a new 'category' column and drops old 'type' column"

Copilot: [Validation]
⚠️ RISK: Dropping column while old code reads 'type'
  → Backward incompatibility! Old service version will break

Recommendations:
1. Two-phase migration:
   Phase 1: Add 'category' column, keep 'type' (Flyway V1)
   Phase 2: Update all code to use 'category'
   Phase 3: Drop 'type' column (Flyway V2) only after Phase 2 deployed

2. Rollback test (test dropping 'type' and rolling back)

3. Data validation: Ensure all rows have 'category' value before drop

4. Deployment order:
   - Deploy code that reads 'category' (handles missing 'type')
   - Run Flyway migration (Phase 1 & 2)
   - Verify no errors during deployment window
   - Deploy Phase 3 drop in secondary region first

[Provides updated migration scripts]
```

---

---

## QA Skills

### **QA Automation Skill**
📁 Location: `.github/skills/qa-automation/SKILL.md`

**Covers**:
- Postman collection design
- Newman CLI automation
- Test environment setup
- GitHub Actions workflow integration
- Scheduled test execution
- Report generation and analysis
- Test data management
- API regression testing

**Use This Skill When**:
- Building API test suite
- Setting up automated test runs
- Creating test collections
- Designing test environments
- Scheduling regression tests

**Example Invocation**:
```
You: "Use qa-automation skill to help me structure a Postman 
collection for transaction API testing with smoke and regression suites"

Copilot: [Provides]
Collection Structure:
- Auth (login, get token)
- Transaction Creation Tests
  - Happy path (201, check response)
  - Validation error (400, missing amount)
  - Auth error (401, no token)
- Transaction Query Tests
  - List all
  - Filter by date range
  - Filter by category
- Regression Suite
  - All transaction endpoints
  - All error scenarios
  - Performance baseline

Smoke Suite (5 tests):
1. Login
2. Create transaction
3. Query transactions
4. Update transaction
5. Delete transaction

GitHub Actions Workflow:
- Scheduled: daily 2am
- Manual: anytime
- Reports: Newman HTML report uploaded to artifacts
- Notifications: Slack on failure

[Provides sample Postman collection + Newman command]
```

---

---

## Common Skill Workflows

### Workflow 1: **Plan & Implement New Feature**

```
Step 1: Plan with Risk Analysis
You: "Use risk-analysis skill to assess [feature]"
Copilot: Identifies risks, mitigation, testing strategy

Step 2: Plan Tests with Test Strategy
You: "Use test-strategy skill to plan tests for [feature] based on risk"
Copilot: Recommends unit/integration test split and coverage

Step 3: Validate API Design
You: "Use api-contract-review skill to validate my API design"
Copilot: Checks consistency, backward compatibility, error format

Step 4: Implement with Agent
You: "@implementation-agent, implement [feature, following all validation]"
Agent: Generates code with tests

Step 5: Review & Verify
You: "@review-agent, review implementation for [dimensions]"
Agent: Security, correctness, operational readiness check
```

---

### Workflow 2: **Write Comprehensive Tests**

```
Step 1: Plan Tests
You: "Use test-strategy skill to plan tests for PaymentService"
Copilot: Recommends critical paths, unit vs. integration split

Step 2: Learn Unit Testing Patterns
You: "Use unit-testing skill to explain mocking strategy for PaymentService"
Copilot: Explains Mockito patterns, edge cases to test

Step 3: Learn Integration Testing
You: "Use integration-testing skill to explain how to test payment flow end-to-end"
Copilot: Database setup, transaction management, assertions

Step 4: Generate Tests
You: "@unit-test-agent, write unit tests for PaymentService"
Agent: Generates unit tests
You: "@integration-test-agent, write integration tests for payment endpoint"
Agent: Generates integration tests

Step 5: Verify Coverage
mvn jacoco:report  # Check if >80% coverage achieved
```

---

### Workflow 3: **Deploy with Confidence**

```
Step 1: Risk Assessment
You: "Use risk-analysis skill to assess production deployment risk"
Copilot: Identifies blockers, mitigation, go/no-go criteria

Step 2: Observability Design
You: "Use devops-observability skill to design monitoring for [service]"
Copilot: Metrics, logging, tracing, dashboards, SLOs

Step 3: Alerting Design
You: "Use exception-alerting skill to design alert rules for [service]"
Copilot: KQL queries, thresholds, action groups, escalation

Step 4: Release Readiness
You: "Use aks-release-gate skill to validate deployment readiness"
Copilot: Checklist, blockers, go/no-go decision

Step 5: Deploy
Once all gates passed:
You: Push to main → triggers cd-aks.yml workflow → deploys to AKS
```

---

### Workflow 4: **Audit Secrets Handling**

```
Step 1: Review Security
You: "Use keyvault-secrets-audit skill to audit this code for secret safety"
Copilot: Identifies hardcoded secrets, unsafe logging, improper caching

Step 2: Fix Issues
You: "@implementation-agent, fix secrets handling: [issues from audit]"
Agent: Updates code to use Key Vault, safe caching, etc.

Step 3: Re-audit
You: "Use keyvault-secrets-audit skill to verify secrets fix"
Copilot: Confirms all secrets properly handled
```

---

---

## Tips & Best Practices

### ✅ Using Skills Effectively

1. **Read Skill First, Then Act**
   ```
   ❌ Bad: "@implementation-agent, write unit tests"
   ✅ Good:
     Step 1: Use unit-testing skill to understand patterns
     Step 2: @unit-test-agent, write tests following unit-testing skill
   ```

2. **Use Skills for Uncertainty**
   - Before designing API → Use api-contract-review skill
   - Before deploying → Use aks-release-gate skill
   - Before test planning → Use test-strategy skill

3. **Combine Skills for Complex Work**
   - Major refactor: risk-analysis + test-strategy + review-agent
   - New service: devops-observability + exception-alerting + aks-release-gate
   - Feature: api-contract-review + test-strategy + implementation-agent

4. **Chain Skills with Agents**
   ```
   Skill (guidance) → Agent (execution) → Skill (validation)
   
   Example:
   1. Use test-strategy skill (what to test)
   2. @unit-test-agent (generate tests)
   3. Use unit-testing skill (verify quality)
   ```

5. **Reference Skill in Agent Request**
   ```
   You: "@implementation-agent, implement following api-contract-review skill:
   - POST endpoint for user signup
   - Request validation: email format, password strength
   - Response: 201 with user ID, or 400 with validation errors
   - Backward compatible with existing v1 endpoints"
   ```

### ❌ Common Mistakes

1. **Not Reading Skill First**
   - Causes: Code doesn't follow patterns, poor test quality
   - Fix: Always use skill first before agent

2. **Skipping Validation Skills**
   - Missing: api-contract-review, risk-analysis, aks-release-gate
   - Result: Surprises in review, failed deployments
   - Fix: Make these skills mandatory before action

3. **Not Combining Skills**
   - Assumes: One skill is enough
   - Reality: Complex work needs multiple skills
   - Fix: Chain skills for better results

4. **Ignoring Skill Recommendations**
   - Skill says: "HIGH RISK, requires intensive testing"
   - Developer: Skips integration tests anyway
   - Result: Production bugs
   - Fix: Follow skill guidance strictly

---

## Quick Skill Reference

| Goal | Use This Skill | Invocation |
|------|----------------|-----------|
| Learn unit testing | unit-testing | `Use unit-testing skill to explain [scenario]` |
| Learn integration testing | integration-testing | `Use integration-testing skill to guide me on [test]` |
| Plan test coverage | test-strategy | `Use test-strategy skill to plan tests for [feature]` |
| Design API | api-contract-review | `Use api-contract-review skill to validate my API` |
| Assess risk | risk-analysis | `Use risk-analysis skill to assess [change]` |
| Audit secrets | keyvault-secrets-audit | `Use keyvault-secrets-audit skill to review [code]` |
| Design monitoring | devops-observability | `Use devops-observability skill to design monitoring for [service]` |
| Design alerting | exception-alerting | `Use exception-alerting skill to design alerts for [service]` |
| Pre-deployment check | aks-release-gate | `Use aks-release-gate skill to validate readiness` |
| Validate migration | db-migration-safety | `Use db-migration-safety skill to validate [migration]` |
| Setup test automation | qa-automation | `Use qa-automation skill to structure [test suite]` |

---

## Need Help?

1. **Unsure which skill to use?** → See Quick Skill Reference table above
2. **Want to learn best practices?** → `Use [skill-name] skill to explain [topic]`
3. **Before taking action?** → Check relevant skill first
4. **Combined with agents?** → Use skill for guidance, agent for execution

Happy learning!
