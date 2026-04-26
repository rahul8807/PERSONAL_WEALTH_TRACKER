---
name: incident-triage
description: Rapid production incident triage for Spring Boot services on AKS. Use when users report outages, spikes, latency, or authentication failures.
license: MIT
---

# Incident Triage Playbook

Use this workflow when diagnosing active incidents in this repository.

## Objectives
- Stabilize service quickly.
- Contain blast radius.
- Identify likely root-cause candidates.
- Prepare a minimal-risk rollback or hotfix path.

## Workflow
1. Confirm incident scope:
- What is failing (endpoint, workflow, background job)?
- Which environments are impacted?
- Start time and severity (Sev1-Sev4).

2. Validate platform health first:
- Check readiness/liveness failures.
- Check pod restarts, HPA events, and deployment rollouts.
- Confirm DB and LDAP dependency status.

3. Trace request path:
- Correlate by requestId/traceId.
- Identify first failing component.
- Distinguish auth failures, DB failures, and downstream dependency failures.

4. Classify incident type:
- Auth/token issue
- Data access/migration issue
- Capacity or performance issue
- Configuration/secret rotation issue
- Regression from recent release

5. Containment actions:
- Recommend the safest first move (rollback, disable feature flag, scale out, throttle traffic).
- Avoid broad risky changes during active impact.

6. Root-cause hypothesis:
- Provide top 1-3 hypotheses with evidence and confidence.

7. Recovery plan:
- Immediate remediation steps.
- Verification checks and success criteria.
- Post-incident follow-up tasks.

## Output Template
- Incident summary
- Impacted users/systems
- Evidence collected
- Probable cause(s)
- Mitigation applied/proposed
- Verification status
- Next actions and owners

## Guardrails
- Do not expose secrets, tokens, or PII.
- Prefer reversible mitigations first.
- Clearly mark assumptions vs confirmed evidence.
