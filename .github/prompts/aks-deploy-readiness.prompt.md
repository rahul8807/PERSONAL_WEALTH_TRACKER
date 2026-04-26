---
agent: 'agent'
description: 'Review AKS deployment readiness for reliability, security, and observability'
---

Assess whether this service is ready for AKS deployment.

Inputs:
- Manifest scope: ${input:scope:k8s folder paths}
- Environment: ${input:env:dev, stage, prod}
- Release type: ${input:release:feature, patch, hotfix}

Checklist:
- Readiness/liveness probes are configured and accurate.
- Resource requests and limits exist for every container.
- Secrets are sourced through Key Vault CSI, not plaintext values.
- Graceful shutdown settings are aligned with pod termination behavior.
- Pod disruption and anti-affinity rules are present for HA.
- Logging, traces, and metrics are observable in Azure Monitor/App Insights.

Output:
1. Go/No-Go decision
2. Blockers
3. Recommended manifest changes
4. Post-deploy verification checklist
5. Rollback triggers
