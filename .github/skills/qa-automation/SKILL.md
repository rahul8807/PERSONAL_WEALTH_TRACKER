---
name: qa-automation
description: QA automation workflow for API regression with Postman/Newman and scheduled GitHub Actions execution.
license: MIT
---

# QA Automation Skill

Use this skill for repeatable QA checks in CI/scheduled runs.

## Objectives
- Maintain reliable smoke and regression API suites.
- Ensure QA results are reportable and actionable.
- Keep coverage aligned with critical business journeys.

## Required Repository Conventions
- Postman collection: `qa/postman/finance-tracker.postman_collection.json`
- Optional Postman environment: `qa/postman/finance-tracker.postman_environment.json`
- Workflow integration: `.github/workflows/qa-automation.yml`
- Java QA test naming: `*E2E*`, `*Qa*`, `*Regression*`

## QA Coverage Checklist
- Authentication and authorization paths
- Core transaction/budget/account workflows
- Negative/error scenarios
- Data consistency and contract checks
- Basic non-functional assertions (latency thresholds where appropriate)

## Output Template
1. Suite coverage matrix
2. Added/updated QA assets
3. CI schedule and run instructions
4. Flaky test mitigation notes
