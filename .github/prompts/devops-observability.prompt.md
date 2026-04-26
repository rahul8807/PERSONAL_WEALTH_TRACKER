---
agent: 'agent'
description: 'Design production-grade DevOps observability for Spring Boot on AKS with metrics, traces, logs, dashboards, and SLOs'
---

Create a high-observability DevOps plan and implementation package.

Inputs:
- Scope: ${input:scope:service, platform, or both}
- Environment: ${input:env:dev, stage, prod}
- SLO targets: ${input:slo:latency/error/availability targets}

Requirements:
- Include logs, metrics, traces, and dependency telemetry.
- Use Micrometer + OpenTelemetry + Azure Monitor/App Insights conventions.
- Define RED (Rate, Errors, Duration) and USE (Utilization, Saturation, Errors) views.
- Add dashboard sections for business + platform signals.
- Add alert rules with severity mapping and noise controls.

Output:
1. Telemetry design
2. Metric and tag definitions
3. Dashboard layout and KQL queries
4. Alert catalog (Sev1-Sev4)
5. Runbook and ownership mapping
