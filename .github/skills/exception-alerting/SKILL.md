---
name: exception-alerting
description: Build exception-centric alerting with Azure Monitor KQL, thresholds, dimensions, action groups, and escalation/runbook design.
license: MIT
---

# Exception Alerting Skill

Use this skill to implement reliable alerting for application exceptions.

## Objectives
- Detect exceptions that impact users.
- Catch regressions fast after deployments.
- Route incidents to the right responders.

## Alert Types
1. Absolute exception volume
2. Exception rate relative to request volume
3. Burst detection for repeated same exception
4. Endpoint-specific critical exception rules
5. Dependency exception propagation signals

## Rule Design Principles
- Prefer dimension-based alerts (role, operation, endpoint, exception type).
- Use short windows for fast detection and longer windows for trend confirmation.
- Require minimum sample size to avoid low-traffic noise.
- Distinguish retriable vs non-retriable exception patterns.

## Escalation
- Sev1: high-volume critical exceptions impacting core flows.
- Sev2: sustained elevated exception rate.
- Sev3: intermittent but recurring exceptions.
- Sev4: informational anomaly for follow-up.

## Output Template
1. KQL rules
2. Threshold matrix
3. Action-group routing
4. Validation + game-day checklist
