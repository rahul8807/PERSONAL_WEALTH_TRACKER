# Developer Guide - Agents & Skills Workflow

This guide explains how to use Copilot agents and skills to accelerate your development workflow for the Personal Finance Tracker. Learn what to ask, which agents/skills to invoke, and how to use them together.

---

## Table of Contents

1. [Quick Start](#quick-start)
2. [Agents vs Skills](#agents-vs-skills)
3. [Developer-Focused Agents](#developer-focused-agents)
4. [Developer-Focused Skills](#developer-focused-skills)
5. [Common Workflows](#common-workflows)
6. [How to Invoke Agents & Skills](#how-to-invoke-agents--skills)
7. [Best Practices](#best-practices)
8. [Troubleshooting](#troubleshooting)

---

## Quick Start

### For Implementing a Feature
```
You: "I need to add user profile update endpoint with validation. @implementation-agent"
→ Agent plans API design, creates controller + service + tests
```

### For Writing Tests
```
You: "Write unit tests for TransactionService. @unit-test-agent"
→ Agent generates JUnit 5 + Mockito tests with edge cases
```

### For Code Review
```
You: "Review my PR for security issues. @review-agent"
→ Agent checks correctness, security, migration safety, operational readiness
```

### For Understanding Codebase
```
You: "What does the TransactionRepository do? Tell me thoroughly. @Explore"
→ Agent explores the codebase and explains functionality
```

---

## Agents vs Skills

| Aspect | Agents | Skills |
|--------|--------|--------|
| **Purpose** | Autonomous execution of complex tasks | Guidelines + patterns + templates |
| **Invocation** | `@agent-name` in chat or explicit request | Ask Copilot to "use [skill name] skill" |
| **Output** | Generated code, test files, plans, reviews | Knowledge transfer, best practices, checklists |
| **Interaction** | Set and forget (autonomous) | Interactive guidance + follow-up questions |
| **Best For** | Implementation, testing, reviews, planning | Learning, validation, architecture |

### Example
- **Agent**: "Implement pagination for transactions API" → generates code
- **Skill**: "How should I structure repository layer?" → explains patterns + examples

---

## Developer-Focused Agents

### 1. `@implementation-agent`
**Purpose**: Implement backend features with production-safe patterns

**Use When**:
- Adding new REST endpoints
- Building service layer business logic
- Creating database access layer (repositories)
- Implementing auth or security features

**How to Invoke**:
```
@implementation-agent, implement [feature description]

Examples:
- "@implementation-agent, implement user profile update endpoint with validation"
- "@implementation-agent, add transaction filtering by date range and category"
- "@implementation-agent, create password reset flow with email verification"
```

**What It Does**:
✅ Follows DTO-first API design  
✅ Creates service layer (no direct repo calls in controller)  
✅ Uses constructor injection  
✅ Returns `ResponseEntity<ApiResponse<T>>`  
✅ Adds secrets to Key Vault (not hardcoded)  
✅ Generates unit & integration tests  

**Output**: Fully tested, production-ready code

---

### 2. `@unit-test-agent`
**Purpose**: Write comprehensive unit tests using JUnit 5 + Mockito

**Use When**:
- Need unit tests for a service or utility
- Want edge case coverage
- Testing business logic with mocked dependencies

**How to Invoke**:
```
@unit-test-agent, write unit tests for [class/method]

Examples:
- "@unit-test-agent, write unit tests for TransactionService"
- "@unit-test-agent, add edge case tests for BudgetCalculator"
- "@unit-test-agent, test authentication filter chain"
```

**What It Does**:
✅ Uses JUnit 5 (@Test, @BeforeEach, @ParameterizedTest)  
✅ Mocks dependencies with Mockito  
✅ Tests success paths + exceptions + edge cases  
✅ Verifies service interactions  
✅ Follows naming convention: `test[Method][Scenario][Expected]`  

**Output**: Test file with 8-15 test cases, high coverage (>80%)

---

### 3. `@integration-test-agent`
**Purpose**: Create Spring Boot integration tests for APIs and repositories

**Use When**:
- Testing full API endpoint flow (controller → service → repo)
- Testing repository queries and transactions
- Validating end-to-end transaction flows
- Need database interaction tests

**How to Invoke**:
```
@integration-test-agent, write integration tests for [feature]

Examples:
- "@integration-test-agent, write integration tests for transaction creation flow"
- "@integration-test-agent, test user authentication endpoints end-to-end"
- "@integration-test-agent, add repository tests for complex queries"
```

**What It Does**:
✅ Uses `@SpringBootTest` for application context  
✅ Sets up test database (H2 in-memory)  
✅ Tests real HTTPClient requests  
✅ Verifies database state changes  
✅ Tests transactional behavior  
✅ Validates error responses  

**Output**: Integration test file with full flow validation

---

### 4. `@review-agent`
**Purpose**: Deep code review for correctness, security, and operational readiness

**Use When**:
- Before pushing PR (self-review)
- Validating migration safety
- Security audit needed
- Checking operational readiness (monitoring, logging)

**How to Invoke**:
```
@review-agent, review [file/filePath/PRbranch] for [dimension]

Examples:
- "@review-agent, review src/main/java/com/finance/TransactionService.java"
- "@review-agent, review feature branch for security vulnerabilities"
- "@review-agent, review database migration for rollback safety"
- "@review-agent, review new controller for API contract correctness"
```

**What It Reviews**:
✅ Correctness (logic, null checks, error handling)  
✅ Security (injection, secret exposure, auth checks)  
✅ Migration safety (backward compatibility, rollback)  
✅ Operational readiness (logging, observability, monitoring)  
✅ Performance (N+1 queries, caching strategies)  

**Output**: Issue list with severity + remediation steps

---

### 5. `@planning-agent`
**Purpose**: Plan backend changes with risk-aware architecture and rollout guidance

**Use When**:
- Planning a major feature
- Evaluating implementation approaches
- Assessing risk before development
- Designing API contract

**How to Invoke**:
```
@planning-agent, plan [feature description]

Examples:
- "@planning-agent, plan multi-currency transaction support"
- "@planning-agent, design expense categorization refactor"
- "@planning-agent, plan migration from UUID to numeric IDs"
```

**What It Does**:
✅ Evaluates architecture options  
✅ Identifies risks (backward compatibility, performance, security)  
✅ Creates rollout plan  
✅ Proposes API contract  
✅ Estimates effort  
✅ Recommends testing strategy  

**Output**: Architecture plan with risk assessment + rollout steps

---

### 6. `@Explore`
**Purpose**: Fast read-only codebase exploration and Q&A

**Use When**:
- Onboarding to codebase
- Understanding existing code
- Finding where code is located
- Learning how features work

**How to Invoke**:
```
@Explore, [question] Tell me [quick/medium/thorough]

Examples:
- "@Explore, how does transaction creation work? Tell me thorough"
- "@Explore, where is the budget calculation logic? Tell me quick"
- "@Explore, what's the user authentication flow? Tell me medium"
```

**What It Does**:
✅ Searches and reads relevant files  
✅ Traces code paths  
✅ Explains functionality  
✅ Identifies key classes/methods  

**Output**: Code explanation with file references

---

## Developer-Focused Skills

### These are loaded automatically or via Copilot. Learn them first:

#### 1. **Unit Testing Skill**
📌 Read: `.github/skills/unit-testing/SKILL.md`

**Covers**:
- JUnit 5 best practices
- Mockito patterns
- Edge case identification
- Test naming conventions
- Assertion libraries

**Use Before**: Writing unit tests

---

#### 2. **Integration Testing Skill**
📌 Read: `.github/skills/integration-testing/SKILL.md`

**Covers**:
- Spring Boot test setup
- TestContainers for databases
- End-to-end flow testing
- Repository testing patterns
- Transaction rollback verification

**Use Before**: Writing integration tests

---

#### 3. **Test Strategy Skill**
📌 Read: `.github/skills/test-strategy/SKILL.md`

**Covers**:
- Risk-based test planning
- Coverage matrix by layer (unit/integration/e2e)
- What to test vs. what to skip
- Critical path identification

**Use When**: Planning tests for new feature

---

#### 4. **API Contract Review Skill**
📌 Read: `.github/skills/api-contract-review/SKILL.md`

**Covers**:
- REST API consistency
- Request/response standards
- Error response formats
- Backward compatibility
- Validation rules

**Use Before**: Finalizing API design

---

#### 5. **Risk Analysis Skill**
📌 Read: `.github/skills/risk-analysis/SKILL.md`

**Covers**:
- Risk scoring framework
- Impact assessment
- Mitigation planning
- Go/no-go decision making

**Use When**: Planning major changes

---

#### 6. **Code Instructions** (in `.github/instructions/`)
Read these IN ORDER before coding:

1. **dependency-standards.md** - Maven, versions, approved libraries
2. **architecture-and-domain.md** - Domain model, bounded contexts
3. **coding-api-database.md** - Spring Boot patterns (DTOs, services, repos)
4. **security-and-auth.md** - JWT, Key Vault, secure coding
5. **observability-and-logging.md** - Structured logging, tracing

---

## Common Workflows

### Workflow 1: **Implement New Feature (Start to Finish)**

```
Step 1: Plan
You: "@planning-agent, plan [feature]"
Agent: Returns architecture + API design + risk assessment
Review: Check for blockers, Q&A with agent

Step 2: Validate API Contract
You: "Use api-contract-review skill to validate my API design"
Copilot: Guides on REST consistency, error formats, validation

Step 3: Implement
You: "@implementation-agent, implement [feature with full details from plan]"
Agent: Generates controller + service + repository + tests

Step 4: Review Code
You: "@review-agent, review src/main/java/com/finance/[Feature]*.java"
Agent: Security, correctness, operational readiness check

Step 5: Push to GitHub
Push → triggers CI workflow (tests, SAST, dependency check)
```

---

### Workflow 2: **Add Unit Tests to Existing Service**

```
Step 1: Read Instruction
You: Read .github/skills/unit-testing/SKILL.md

Step 2: Understand Test Strategy
You: "Use test-strategy skill for TransactionService"
Copilot: What to test, coverage targets

Step 3: Generate Tests
You: "@unit-test-agent, write unit tests for TransactionService"
Agent: Generates JUnit 5 tests with Mockito mocks

Step 4: Run Locally
mvn test -Dtest=TransactionServiceTest

Step 5: Verify Coverage
mvn jacoco:report  # Check test coverage report
```

---

### Workflow 3: **Create API Endpoint with Validation**

```
Step 1: Read Standards
You: Read .github/instructions/coding-api-database.md

Step 2: Plan API Design
You: "@planning-agent, design user profile update endpoint"
Agent: Proposes DTO, validation rules, error responses

Step 3: Validate API Contract
You: "Use api-contract-review skill on my proposed API"
Copilot: Validation, consistency, backward compatibility check

Step 4: Implement
You: "@implementation-agent, implement user profile update with validation"
Agent: Controller + DTOs + service + validation + tests

Step 5: Review & Test
You: "@review-agent, review the implementation"
Agent: Security (auth checks), validation completeness, error handling
```

---

### Workflow 4: **Investigate & Fix Bug**

```
Step 1: Understand the Code
You: "@Explore, how does transaction creation work? Tell me thorough"
Agent: Explains flow with file references

Step 2: Create Failing Test (TDD)
You: "@unit-test-agent, write test for [bug scenario]"
Agent: Generates test that reproduces the bug

Step 3: Implement Fix
You: "@implementation-agent, fix [bug description]"
Agent: Implements fix + ensures tests pass

Step 4: Review
You: "@review-agent, review the fix for correctness"
Agent: Validates fix doesn't break anything else
```

---

## How to Invoke Agents & Skills

### Method 1: Direct Agent Invocation (Fastest)
```
You: "@agent-name, [task description]"

Example:
You: "@implementation-agent, implement pagination for transactions API 
with limit/offset parameters and total count response"
```

**When to Use**: Clear, single task that agent can execute autonomously

---

### Method 2: Ask Copilot to Use a Skill
```
You: "Use [skill-name] skill to [guidance/validation task]"

Example:
You: "Use unit-testing skill to guide me on testing TransactionService"
Copilot: Loads skill from .github/skills/unit-testing/SKILL.md and provides guidance
```

**When to Use**: Learning best practices, validating design, getting guidance

---

### Method 3: Multi-Agent Workflow
```
Step 1: You: "@planning-agent, plan [feature]"
Step 2: (Review plan, iterate)
Step 3: You: "@implementation-agent, implement based on: [plan summary]"
Step 4: You: "@unit-test-agent, add comprehensive tests for [implementation]"
Step 5: You: "@review-agent, review the complete implementation"
```

**When to Use**: Complex features requiring plan → impl → test → review

---

### Method 4: Skill Chain (Sequential Reading)
```
You: "Read these skills in order and guide me:
1. test-strategy skill
2. unit-testing skill
3. Then help me plan tests for PaymentProcessor"
```

**When to Use**: Learning new domain, planning multi-faceted work

---

## Best Practices

### ✅ DO's

1. **Be Specific**
   - ❌ Bad: "@implementation-agent, add a feature"
   - ✅ Good: "@implementation-agent, add expense categorization endpoint that accepts POST /expenses/{id}/categories with categoryId and returns updated expense"

2. **Provide Context**
   - Include requirements, constraints, related files
   - Reference existing patterns from codebase
   - Mention security/performance concerns

3. **Use Agents in Sequence**
   - Plan → Implement → Test → Review
   - Don't skip planning for clarity

4. **Read Instructions First**
   - Copilot will reference `.github/instructions/` rules
   - Following rules saves review iterations
   - Read Load Order in `copilot-instructions.md`

5. **Validate Major Changes**
   - Plan before impl for architecture changes
   - Use review-agent before pushing
   - Use skill guidance for unfamiliar patterns

6. **Test Comprehensively**
   - Unit tests for service logic (unit-test-agent)
   - Integration tests for API flows (integration-test-agent)
   - Use test-strategy skill for coverage planning

### ❌ DON'Ts

1. **Don't Skip the Plan**
   - Major features need planning first
   - Saves rework and code review cycles

2. **Don't Hardcode Secrets**
   - Always use Azure Key Vault
   - review-agent will catch this
   - See security-and-auth.md

3. **Don't Return JPA Entities from Controllers**
   - Always use DTOs
   - coding-api-database.md enforces this

4. **Don't Write Deprecated Code**
   - No `WebSecurityConfigurerAdapter`
   - No Spring Cloud Sleuth (use Micrometer + OpenTelemetry)
   - No `com.microsoft.azure` SDK v1

5. **Don't Test Everything at Unit Level**
   - Use test-strategy skill to decide
   - Unit tests: pure logic, mocked dependencies
   - Integration tests: real DB, API flow validation

---

## Example Agent Conversations

### Example 1: Feature Implementation

```
You: "@implementation-agent, implement bulk expense upload endpoint
- Accept CSV file with columns: date, amount, category, description 
- Validate all fields before processing
- Return list of created expenses with IDs and errors for invalid rows
- Must support rollback if any row fails
- Require auth header"

Agent: [Generates]
- ExpenseBulkUploadRequest DTO
- ExpenseBulkUploadResponse DTO  
- BulkUploadService with validation logic
- ExpenseController.bulkUpload() endpoint
- Unit tests (validation, rollback scenarios)
- Integration tests (full flow, error handling)
- Follows constructor injection, DTO-first, service layer patterns
```

---

### Example 2: Test Addition

```
You: "@unit-test-agent, write comprehensive unit tests for TransactionService
Focus on: 
- Transaction creation validation
- Insufficient balance check
- Currency conversion edge cases  
- Exception handling"

Agent: [Generates test file with]
- Test setup and mocks
- Success path tests
- Edge case tests (negative amounts, null checks)
- Exception scenario tests
- Parameterized tests for currency combinations
- >85% code coverage
- Mockito verify() for service interactions
```

---

### Example 3: Code Review

```
You: "@review-agent, review src/main/java/com/finance/payment/PaymentController.java
for security vulnerabilities and API correctness"

Agent: [Returns]
- ✅ Auth checks are in place
- ⚠️ SQL injection risk in query builder (line 45)
- ⚠️ Missing input validation on amount field
- ❌ Secret exposed in log statement (line 78)
- ⚠️ API response doesn't match contract (missing field)
- Remediation steps for each issue
```

---

## Troubleshooting

### Issue: Agent Generated Code Doesn't Follow Patterns

**Cause**: Insufficient context or conflicting instructions

**Fix**:
1. Reference specific file from `.github/instructions/`
2. Include relevant code snippet as context
3. Ask agent to follow specific pattern
4. Example: "@implementation-agent, implement following coding-api-database.md patterns: [quote relevant section]"

---

### Issue: Test Coverage is Low

**Cause**: Agent didn't cover all paths or edge cases

**Fix**:
1. Ask specifically: "write tests for these scenarios: [list]"
2. Use test-strategy skill first to identify what to test
3. Ask for parameterized tests for variations
4. Run `mvn jacoco:report` to identify gaps

---

### Issue: Code Review Found Many Issues

**Cause**: Missed step in workflow

**Fix**:
1. Always run `@review-agent` before pushing
2. Address issues before creating PR
3. If pattern is unclear, ask Copilot to explain instruction first
4. Reference instruction file in implementation request

---

### Issue: Don't Know Which Agent to Use

**Cause**: Multiple agents could work

**Decision Tree**:
```
Is it code implementation? → @implementation-agent
Is it writing tests? → @unit-test-agent or @integration-test-agent
Is it code review? → @review-agent
Is it planning? → @planning-agent
Is it learning codebase? → @Explore
Is it guidance on patterns? → Ask Copilot to use [skill-name] skill
```

---

## Quick Reference Card

| Task | Agent/Skill | Command |
|------|-------------|---------|
| Implement feature | implementation-agent | `@implementation-agent, implement [feature]` |
| Write unit tests | unit-test-agent | `@unit-test-agent, write tests for [class]` |
| Write integration tests | integration-test-agent | `@integration-test-agent, test [flow]` |
| Code review | review-agent | `@review-agent, review [file/branch]` |
| Plan feature | planning-agent | `@planning-agent, plan [feature]` |
| Explore code | Explore | `@Explore, how does [feature] work? Tell me medium` |
| Learn testing patterns | unit-testing skill | `Use unit-testing skill to explain [scenario]` |
| Learn API design | api-contract-review skill | `Use api-contract-review skill for my API` |
| Understand risk | risk-analysis skill | `Use risk-analysis skill for [change]` |
| Read standards | Read instructions | `Read .github/instructions/[filename].md` |

---

## Need Help?

1. **Confused about agent?** → Ask Copilot: "What should I use @[agent] for?"
2. **Stuck on implementation?** → `@Explore, show me how this feature works`
3. **Want to learn patterns?** → `Use [skill-name] skill to explain [topic]`
4. **Before major change?** → `@planning-agent, plan [feature], then guide me through implementation`

Happy coding!
