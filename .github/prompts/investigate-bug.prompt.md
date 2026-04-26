---
agent: 'agent'
description: 'Investigate and fix a production bug with root-cause and regression test'
---

Investigate a backend defect and propose or implement a fix.

Inputs:
- Symptom: ${input:symptom:what failed}
- Reproduction details: ${input:repro:steps, payload, environment}
- Severity: ${input:severity:sev1, sev2, sev3, sev4}

Process:
- Reconstruct failure path from logs, code, and tests.
- Identify root cause and contributing factors.
- Provide minimal-risk fix first; suggest deeper hardening second.
- Add a regression test that fails before and passes after.
- Note whether data repair is required.

Output sections:
1. Root cause
2. Impacted components
3. Proposed fix
4. Regression tests
5. Operational follow-up (alerts, dashboards, runbook updates)
