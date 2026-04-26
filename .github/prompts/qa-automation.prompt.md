---
agent: 'agent'
description: 'Build and maintain QA automation assets (Postman/Newman + Java regression tagging)'
---

Create or improve QA automation for this repository.

Inputs:
- Suite type: ${input:suite:smoke, regression, full}
- Target base URL: ${input:base_url:API base URL}
- Endpoints/features: ${input:features:list the key flows}

Requirements:
- Maintain Postman collection at `qa/postman/finance-tracker.postman_collection.json`.
- Optional environment file at `qa/postman/finance-tracker.postman_environment.json`.
- Include assertions for status codes, response schema, and business invariants.
- Ensure compatibility with `.github/workflows/qa-automation.yml`.
- For Java QA tests use names with `*E2E*`, `*Qa*`, or `*Regression*`.

Output:
1. QA automation coverage matrix
2. Collection updates
3. Example failing and passing cases
4. CI/cron execution notes
