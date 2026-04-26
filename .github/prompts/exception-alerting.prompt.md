---
agent: 'agent'
description: 'Create exception-focused alerting strategy with KQL queries, thresholds, action groups, and anti-noise tuning'
---

Design and implement exception alerting for this backend.

Inputs:
- Target service/role: ${input:service:finance-tracker-backend}
- Alert sensitivity: ${input:sensitivity:high, medium, low}
- Alert window: ${input:window:5m, 10m, 15m}

Requirements:
- Alert on uncaught exceptions, error-rate spikes, and repeated same-exception bursts.
- Split by useful dimensions (cloud role, operation, endpoint) to reduce noisy aggregate alerts.
- Provide static + dynamic threshold options.
- Include anti-flapping controls and escalation paths.
- Provide KQL queries and sample action-group routing.

Output:
1. Exception alert rule set
2. KQL queries per rule
3. Severity and escalation matrix
4. Tuning guidance (false positive reduction)
5. Validation checklist
