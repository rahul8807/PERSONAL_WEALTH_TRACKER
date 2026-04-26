# Personal Finance Tracker - .github Documentation

Welcome! This folder contains the operational and development guidance for the Personal Finance Tracker. Use this guide to understand where to start based on your role.

---

## Quick Navigation by Role

### 👤 Business Analyst / Product Owner
**Starting Point:** Understanding requirements, APIs, and test coverage

1. **Domain & Architecture**
   - Read: [architecture-and-domain.md](./instructions/architecture-and-domain.md)
   - Understand the domain model, bounded contexts, and API design philosophy
   - Review: [API Contract Review Skill](./skills/api-contract-review/SKILL.md) to understand REST standards

2. **API Testing & Validation**
   - Review: [qa-automation.md](./qa-automation.md) for available test suites
   - Access: `qa/postman/` for API collections and test environment definitions
   - Check: [QA Automation Skill](./skills/qa-automation/SKILL.md) to see how tests are organized

3. **Risk & Release Management**
   - Use: [Risk Analysis Skill](./skills/risk-analysis/SKILL.md) to evaluate release impact
   - Reference: [AKS Release Gate Skill](./skills/aks-release-gate/SKILL.md) for go/no-go criteria
   - Review: [azure-runtime-and-deployment.md](./instructions/azure-runtime-and-deployment.md) for deployment targets

---

### 👨‍💻 Backend Developer
**Starting Point:** Development environment, coding standards, and local setup

1. **Tech Stack & Standards** (READ IN ORDER)
   - [dependency-standards.md](./instructions/dependency-standards.md) - Maven, versioning, dependency rules
   - [coding-api-database.md](./instructions/coding-api-database.md) - Spring Boot patterns, DTOs, repositories
   - [security-and-auth.md](./instructions/security-and-auth.md) - JWT, Key Vault, secure coding practices

2. **Development Stack**
   - **Language:** Java 17
   - **Framework:** Spring Boot 3.x
   - **Build Tool:** Maven
   - **Key Dependencies:** 
     - Azure SDK v2 (`com.azure.*`)
     - Spring Security (latest, no deprecated APIs)
     - Micrometer + OpenTelemetry
     - JPA/Hibernate for persistence
     - MapStruct for DTO mapping

3. **Code Quality & Testing**
   - [unit-testing.md](./skills/unit-testing/SKILL.md) - JUnit 5 + Mockito patterns
   - [integration-testing.md](./skills/integration-testing/SKILL.md) - Spring Boot integration tests
   - Follow: Constructor injection, DTOs, service layer logic

4. **Key Architecture Rules**
   - ✅ Controllers → Services → Repositories
   - ✅ Never return JPA entities; use DTOs
   - ✅ Standard response: `ResponseEntity<ApiResponse<T>>`
   - ✅ Secrets in Azure Key Vault (never hardcoded)
   - ✅ Micrometer Tracing + OpenTelemetry (no Spring Cloud Sleuth)

5. **Getting Started**
   ```bash
   # Clone and setup
   git clone <repo>
   cd personal_wealth_tracker
   
   # Build locally
   mvn clean install
   
   # Run with Spring profile
   mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=local"
   
   # Run tests
   mvn test
   mvn verify  # includes integration tests
   ```

---

### 🧪 QA Automation Engineer
**Starting Point:** Test infrastructure, automation frameworks, and CI/CD pipelines

1. **QA Automation Setup**
   - Read: [qa-automation.md](./qa-automation.md) for configuration
   - Reference: [QA Automation Skill](./skills/qa-automation/SKILL.md) for Postman/Newman standards

2. **Test Collections**
   - Location: `qa/postman/finance-tracker.postman_collection.json`
   - Environment: `qa/postman/finance-tracker.postman_environment.json`
   - Set Repository Variable: `QA_BASE_URL` = your target API endpoint

3. **Automated Workflows**
   - Location: [workflows/qa-automation.yml](./workflows/qa-automation.yml)
   - Scheduled: Runs on defined schedule (check workflow file)
   - Manual: GitHub Actions → QA Automation → select test suite + target URL
   - Reports: Uploaded as `qa-automation-reports` artifact (Newman HTML/JSON)

4. **Test Suites**
   - `smoke` - Critical paths, fast validation
   - `regression` - Comprehensive API coverage
   - Custom tests can extend the collection

5. **CI/CD Integration**
   - Automated on: PRs, releases, scheduled runs
   - Pre-deployment validation: [db-migration-check.yml](./workflows/db-migration-check.yml)
   - Code quality: [codeql.yml](./workflows/codeql.yml)

---

### 🚀 DevOps / SRE - Deployment & Monitoring
**Starting Point:** AKS deployment, observability, alerting, and operational readiness

#### **A. Deployment & Infrastructure**

1. **Platform & Kubernetes**
   - Target: Azure Kubernetes Service (AKS)
   - Read: [azure-runtime-and-deployment.md](./instructions/azure-runtime-and-deployment.md)
   - Manifests: `/k8s/` (Deployment, Service, HPA, PDB, ConfigMap, Secrets)

2. **Docker & Image Build**
   - Base Image: `eclipse-temurin:17-jre-alpine`
   - Health Check: `/actuator/health`
   - App Insights Agent: `-javaagent:/app/applicationinsights-agent.jar`
   - Workflow: [cd-aks.yml](./workflows/cd-aks.yml) builds and deploys

3. **Kubernetes Configuration**
   - Readiness Probe: `/actuator/health/readiness`
   - Liveness Probe: `/actuator/health/liveness`
   - Resource Requests/Limits: Configure cpu/memory
   - Pod Anti-Affinity: Spread replicas across nodes
   - Termination Grace Period: 60 seconds

4. **Secrets Management**
   - Store in: Azure Key Vault
   - Access via: Managed Identity + CSI Driver
   - Never use env vars for secrets
   - Naming: `finance-tracker-{env}-{secret-name}`
   - Reference: [keyvault-secrets-audit.md](./skills/keyvault-secrets-audit/SKILL.md)

#### **B. Observability & Monitoring**

1. **Three Pillars**
   - **Metrics:** RED (request rate, error rate, latency), JVM, dependencies
   - **Traces:** End-to-end correlation via OpenTelemetry
   - **Logs:** Structured JSON with `traceId`, `spanId`, `requestId`, `userId`

2. **Getting Started with Observability**
   - Read: [devops-observability.md](./skills/devops-observability/SKILL.md)
   - Baseline: [exception-alerting-baseline.md](./observability/exception-alerting-baseline.md)
   - Tool: Azure Application Insights + Azure Monitor

3. **Exception Alerting**
   - Reference: [exception-alerting.md](./skills/exception-alerting/SKILL.md)
   - Setup: KQL queries, thresholds, action groups, escalation rules
   - Anti-noise: Dimension filters, min-occurrence, suppression windows
   - Severity Levels: Sev1 (critical), Sev2 (high), Sev3 (medium), Sev4 (low)

4. **Key Metrics to Monitor**
   ```
   - http.server.request.duration (latency percentiles)
   - http.server.request.count (request rate + error distribution)
   - jvm.memory.usage (heap, non-heap)
   - jvm.gc.pause (garbage collection pause time)
   - db.query.duration (database latency)
   - external.call.duration (dependency latency)
   ```

5. **CI/CD for Monitoring**
   - Workflow: [cd-aks.yml](./workflows/cd-aks.yml) deploys with monitoring enabled
   - Workflow: [failure-analysis.yml](./workflows/failure-analysis.yml) analyzes deployment issues

#### **C. Release & Operational Readiness**

1. **Pre-Release Checklist**
   - Reference: [aks-release-gate.md](./skills/aks-release-gate/SKILL.md)
   - Checks: Resilience, observability, security, dependencies
   - Approval: Go/no-go decision framework

2. **Database Migrations**
   - Tool: Flyway
   - Validate: [db-migration-safety.md](./skills/db-migration-safety/SKILL.md)
   - Risk: Rollback capability, compatibility

3. **Incident Response**
   - Use: [incident-triage.md](./skills/incident-triage/SKILL.md) when issues occur
   - Quick diagnosis of outages, latency spikes, auth failures

---

## Project Structure Overview

```
.github/
├── README.md                          👈 You are here
├── copilot-instructions.md           # Entrypoint for AI tool guidance
├── qa-automation.md                  # QA test infrastructure
├── repository-hardening.md           # Security baseline
│
├── instructions/                     # Development & deployment standards
│   ├── dependency-standards.md       # Maven, libraries version rules
│   ├── architecture-and-domain.md    # Domain model & API design
│   ├── coding-api-database.md        # Spring Boot coding patterns
│   ├── security-and-auth.md          # JWT, secrets, secure code
│   ├── azure-runtime-and-deployment.md  # AKS, Docker, K8s
│   └── observability-and-logging.md  # Logging, tracing, metrics
│
├── skills/                           # Reusable operational workflows
│   ├── incident-triage/              # Production troubleshooting
│   ├── risk-analysis/                # Release impact & go/no-go
│   ├── api-contract-review/          # REST API validation
│   ├── test-strategy/                # Test coverage planning
│   ├── aks-release-gate/             # Pre-release readiness
│   ├── keyvault-secrets-audit/       # Secrets compliance
│   ├── db-migration-safety/          # Flyway safety checks
│   ├── unit-testing/                 # JUnit 5 + Mockito
│   ├── integration-testing/          # Spring Boot integration tests
│   ├── qa-automation/                # Postman/Newman playbook
│   ├── devops-observability/         # Metrics, traces, logs, dashboards
│   ├── exception-alerting/           # Azure Monitor alerting
│   └── README.md                     # Skill library overview
│
├── workflows/                        # GitHub Actions CI/CD pipelines
│   ├── ci.yml                        # Build, test, code quality
│   ├── cd-aks.yml                    # Build image, push to ACR, deploy to AKS
│   ├── qa-automation.yml             # Postman/Newman test runs
│   ├── db-migration-check.yml        # Flyway migration validation
│   ├── codeql.yml                    # Security scanning
│   ├── dependency-review.yml         # Dependency vulnerability checks
│   ├── issue-triage.yml              # Automated issue labeling
│   ├── failure-analysis.yml          # Post-deployment diagnostics
│   └── release.yml                   # Release tag & publish
│
├── observability/                    # Monitoring baselines
│   └── exception-alerting-baseline.md # Alert rules & thresholds
│
├── agents/                           # AI agent configurations
├── hooks/                            # Pre-commit, pre-push hooks
└── plugins/                          # Custom build tool plugins
```

---

## Key Workflows & Triggers

| Workflow | Trigger | Purpose |
|----------|---------|---------|
| `ci.yml` | Push, PR | Compile, test, lint, SAST |
| `cd-aks.yml` | Merge to main, manual | Build Docker image, push to ACR, deploy to AKS |
| `qa-automation.yml` | Schedule, manual | Run Postman smoke/regression tests |
| `db-migration-check.yml` | Push to dev branch | Validate Flyway migrations |
| `codeql.yml` | Schedule, push | GitHub CodeQL security analysis |
| `dependency-review.yml` | PR with dependency changes | Review dependency licenses & vulnerabilities |
| `issue-triage.yml` | Issue opened | Auto-label issues (bug, feature, doc) |
| `failure-analysis.yml` | Deployment failure | Collect logs, analyze failure, notify |
| `release.yml` | Manual or tag push | Create release, publish artifacts |

---

## Getting Started Checklist

### Business Analyst
- [ ] Read [architecture-and-domain.md](./instructions/architecture-and-domain.md)
- [ ] Review API contract via [api-contract-review skill](./skills/api-contract-review/SKILL.md)
- [ ] Check available test suites in [qa-automation.md](./qa-automation.md)
- [ ] Understand release criteria in [aks-release-gate skill](./skills/aks-release-gate/SKILL.md)

### Developer
- [ ] Read [copilot-instructions.md](./copilot-instructions.md) (load order: 1→6)
- [ ] Set up Java 17, Maven, Spring Boot 3.x locally
- [ ] Clone repo, run `mvn clean install`
- [ ] Review [unit-testing skill](./skills/unit-testing/SKILL.md) before writing tests
- [ ] Check [security-and-auth.md](./instructions/security-and-auth.md) for secret handling

### QA Automation
- [ ] Read [qa-automation.md](./qa-automation.md)
- [ ] Set `QA_BASE_URL` repository variable
- [ ] Review [qa-automation.yml](./workflows/qa-automation.yml) workflow
- [ ] Import Postman collections from `qa/postman/`
- [ ] Run manual test via GitHub Actions

### DevOps / SRE
- [ ] Read [azure-runtime-and-deployment.md](./instructions/azure-runtime-and-deployment.md)
- [ ] Review [cd-aks.yml](./workflows/cd-aks.yml) deployment pipeline
- [ ] Study [devops-observability skill](./skills/devops-observability/SKILL.md)
- [ ] Set up Azure Monitor/App Insights using [exception-alerting-baseline.md](./observability/exception-alerting-baseline.md)
- [ ] Configure Key Vault secrets (via [keyvault-secrets-audit skill](./skills/keyvault-secrets-audit/SKILL.md))
- [ ] Deploy to AKS and validate [aks-release-gate](./skills/aks-release-gate/SKILL.md) criteria

---

## Common Tasks

### Deploy to AKS
1. Merge to `main` branch → triggers `cd-aks.yml`
2. Workflow builds Docker image, pushes to ACR, updates AKS deployment
3. Monitor: Check deployment status in AKS, verify health probes
4. Validate: Use [aks-release-gate skill](./skills/aks-release-gate/SKILL.md)

### Run QA Tests
1. Set `QA_BASE_URL` variable in repository
2. Go to: GitHub Actions → QA Automation → Run Workflow
3. Select test suite: `smoke` or `regression`
4. Download artifact: `qa-automation-reports` (Newman HTML/JSON)

### Add New Feature (Developer)
1. Create branch from `main`
2. Follow [coding-api-database.md](./instructions/coding-api-database.md) patterns
3. Write unit tests ([unit-testing skill](./skills/unit-testing/SKILL.md))
4. Write integration tests ([integration-testing skill](./skills/integration-testing/SKILL.md))
5. Create PR → triggers `ci.yml`, code review
6. Merge → triggers `cd-aks.yml` for auto-deployment

### Investigate Production Issue
1. Use [incident-triage skill](./skills/incident-triage/SKILL.md)
2. Check logs in Application Insights
3. Query metrics/traces for root cause
4. Review [exception-alerting.md](./skills/exception-alerting/SKILL.md) to prevent recurrence

---

## Key Technologies

| Component | Technology | Version |
|-----------|-----------|---------|
| Language | Java | 17 LTS |
| Framework | Spring Boot | 3.x |
| Build | Maven | 3.9+ |
| Persistence | JPA/Hibernate | - |
| Auth | Spring Security + JWT | Latest |
| Cloud | Azure SDK v2 | Latest |
| Observability | Micrometer + OpenTelemetry | v1.1+ |
| Database | SQL (Flyway migrations) | - |
| Container | Docker (eclipse-temurin:17) | - |
| Orchestration | Kubernetes (AKS) | 1.27+ |
| Monitoring | Azure App Insights | - |
| Alerting | Azure Monitor | - |
| Testing | JUnit 5 + Mockito | - |
| API Testing | Postman/Newman | - |
| CI/CD | GitHub Actions | - |

---

## Support & Resources

- **Code Review Help**: [api-contract-review skill](./skills/api-contract-review/SKILL.md)
- **Deployment Issues**: [failure-analysis.yml](./workflows/failure-analysis.yml), [incident-triage skill](./skills/incident-triage/SKILL.md)
- **Observability Setup**: [devops-observability skill](./skills/devops-observability/SKILL.md), [exception-alerting-baseline.md](./observability/exception-alerting-baseline.md)
- **Security Audit**: [keyvault-secrets-audit skill](./skills/keyvault-secrets-audit/SKILL.md), [security-and-auth.md](./instructions/security-and-auth.md)
- **Testing Strategy**: [test-strategy skill](./skills/test-strategy/SKILL.md)

---

## Document Versions

- **Last Updated:** April 2026
- **Status:** Active
- **Maintainers:** DevOps Team, Engineering Lead

For questions or updates, open an issue or contact the team.
