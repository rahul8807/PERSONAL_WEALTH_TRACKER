---
name: devops-observability
description: End-to-end observability skill for Spring Boot on AKS using metrics, traces, logs, dashboards, SLOs, and actionable alerts.
license: MIT
---

# DevOps Observability Skill

Use this skill to design and operationalize high observability for this project.

## Goals
- Detect failures early.
- Diagnose quickly with correlated telemetry.
- Prevent alert fatigue while preserving critical signal.

## Observability Pillars
1. Metrics
- RED metrics: request rate, error rate, latency percentiles.
- JVM/runtime: memory, GC, threads, CPU.
- Dependency metrics: DB latency/error, external call failures.

2. Logs
- Structured JSON with `traceId`, `spanId`, `requestId`, `userId` (when available).
- Security-safe logging; no sensitive payloads or secrets.

3. Traces
- End-to-end correlation from ingress through DB/dependency calls.
- Capture high-latency spans and failed spans.

4. Dashboards
- Service health, dependency health, error hotspots, and business outcomes.
- Separate operator and business dashboards.

5. Alerts
- Multi-severity alerting (Sev1-Sev4).
- Include burn-rate style alerts where feasible.
- Add anti-noise controls (dimension filters, min-occurrence, suppression windows).

## Output Template
1. Telemetry map
2. Dashboard sections and queries
3. Alert catalog with owners
4. Runbook references and tuning plan
