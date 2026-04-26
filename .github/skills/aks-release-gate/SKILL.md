---
name: aks-release-gate
description: Pre-release gate for AKS readiness, resilience, and observability checks.
license: MIT
---

# AKS Release Gate

Use this skill before merging release-critical backend changes.

## Gate Checklist
1. Deployment safety:
- Resource requests/limits set
- Probes configured and realistic
- Rolling strategy avoids downtime

2. Configuration hygiene:
- ConfigMaps for non-sensitive config only
- Secrets sourced from Key Vault CSI
- No plaintext credentials in manifests

3. Runtime reliability:
- Graceful shutdown configured
- Pod disruption budget present
- Anti-affinity/high availability intent present

4. Observability:
- Logs include request correlation fields
- Traces/metrics export path present
- Alerting hooks identified for high-risk failures

5. Dependency readiness:
- DB, LDAP, and Key Vault health indicators available

## Decision Model
- Go: No blockers
- Go with mitigations: Non-blocking risks accepted
- No-go: Security/reliability blockers unresolved

## Output
- Gate verdict
- Blockers and required fixes
- Post-deploy validation checklist
- Rollback triggers
