# Observability and Exception Alerting Baseline (Azure)

This file provides a baseline alert strategy for high observability and exception detection.

## Prerequisites
- Application Insights connected and receiving telemetry.
- Action Groups configured for on-call channels (email/Teams/PagerDuty/webhook).
- Common Alert Schema enabled.

## Recommended Alert Rules

### 1) High Exception Volume (Sev2)
Window: 5 minutes
Threshold: > 20 exceptions

```kusto
AppExceptions
| where TimeGenerated > ago(5m)
| summarize exceptionCount = count() by bin(TimeGenerated, 5m), cloud_RoleName
| where exceptionCount > 20
```

### 2) Exception Rate Spike vs Requests (Sev1 if sustained)
Window: 5 minutes
Threshold: exceptionRatePct > 5 and requestCount > 100

```kusto
let ex = AppExceptions
| where TimeGenerated > ago(5m)
| summarize exCount = count() by cloud_RoleName;
let req = AppRequests
| where TimeGenerated > ago(5m)
| summarize reqCount = count() by cloud_RoleName;
ex
| join kind=inner req on cloud_RoleName
| extend exceptionRatePct = todouble(exCount) * 100.0 / todouble(reqCount)
| where reqCount > 100 and exceptionRatePct > 5
```

### 3) Burst of Same Exception Type (Sev2)
Window: 10 minutes
Threshold: > 10 for same type + operation

```kusto
AppExceptions
| where TimeGenerated > ago(10m)
| summarize c=count() by cloud_RoleName, operation_Name, type
| where c > 10
| order by c desc
```

### 4) Critical Endpoint Exceptions (Sev1)
Window: 5 minutes
Threshold: any exception on payment/transfer critical routes

```kusto
AppExceptions
| where TimeGenerated > ago(5m)
| where operation_Name has_any ("/api/v1/transactions", "/api/v1/budgets")
| summarize c=count() by cloud_RoleName, operation_Name
| where c > 0
```

### 5) Dependency Failure Correlation (Sev2)
Window: 5 minutes

```kusto
AppDependencies
| where TimeGenerated > ago(5m)
| where Success == false
| summarize failedDeps=count() by cloud_RoleName, target, type
| where failedDeps > 5
```

## Noise Reduction Guidance
- Split by dimensions: `cloud_RoleName`, `operation_Name`, `type`.
- Set minimum sample thresholds (for rate alerts).
- Add suppression windows for repeated duplicates.
- Route Sev1/Sev2 to paging; Sev3/Sev4 to async channels.

## Validation Checklist
1. Trigger synthetic exception in non-prod and verify alert fires.
2. Confirm alert payload includes role/operation dimensions.
3. Verify on-call routing and acknowledgement flow.
4. Tune threshold after one week based on false positive rate.
