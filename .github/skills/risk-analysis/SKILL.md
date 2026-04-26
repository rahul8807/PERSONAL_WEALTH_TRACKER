---
name: risk-analysis
description: Structured engineering risk analysis for backend changes. Use for feature planning, release readiness, and postmortems.
license: MIT
---

# Risk Analysis Framework

Apply this when assessing technical, security, operational, and delivery risk.

## Risk Categories
- Functional correctness
- Security and compliance
- Performance and scalability
- Data integrity and migration
- Operability and observability
- Delivery and rollback complexity

## Process
1. Define change scope:
- Files/components touched
- External dependencies affected
- User-facing behavior changes

2. Identify failure modes:
- What can fail?
- How severe is impact?
- How likely is occurrence?
- How detectable is failure before user impact?

3. Score each risk (1-5):
- Severity
- Likelihood
- Detectability (inverse)
- Priority = Severity x Likelihood x Detectability

4. Propose controls:
- Preventive controls (validation, ownership checks, schema strategy)
- Detective controls (alerts, SLOs, logs, dashboards)
- Corrective controls (rollback, feature flag, runbook)

5. Ship decision:
- Go
- Go with mitigations
- No-go with blockers

## Output Format
- Risk register table
- Top 3 risks and mitigations
- Residual risk after controls
- Release recommendation

## Project-Specific Checks
- DTO boundary respected
- Service-layer authorization checks present
- Key Vault-only secrets handling
- AKS readiness/liveness and graceful shutdown
- Flyway migration safety for rolling deployments
