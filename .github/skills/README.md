# Skill Library

This repository includes reusable skills for Copilot SDK-style skill loading.

## Available Skills
- `incident-triage`: production incident triage workflow for Spring Boot on AKS.
- `risk-analysis`: structured risk scoring and release recommendation.
- `api-contract-review`: REST contract and compatibility review.
- `test-strategy`: risk-based test planning and coverage matrix.
- `aks-release-gate`: AKS deployment readiness and go/no-go checks.
- `keyvault-secrets-audit`: secret handling and Key Vault compliance audit.
- `db-migration-safety`: Flyway migration safety and rollout/rollback planning.
- `unit-testing`: unit-testing workflow and standards using JUnit 5 + Mockito.
- `integration-testing`: Spring Boot integration testing strategy and conventions.
- `qa-automation`: Postman/Newman QA automation playbook for scheduled pipelines.
- `devops-observability`: end-to-end observability design and operations playbook.
- `exception-alerting`: exception-focused Azure Monitor alerting and escalation skill.

## Structure
Each skill is a subdirectory containing `SKILL.md` with YAML frontmatter (`name`, `description`) and markdown instructions.
