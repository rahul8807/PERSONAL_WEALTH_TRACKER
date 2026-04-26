---
name: db-migration-safety
description: Validate Flyway migrations for rollback safety, compatibility, and production rollout risk.
license: MIT
---

# DB Migration Safety

Use this skill for schema/data changes before release.

## Core Principles
- Prefer additive, backward-compatible migration steps.
- Avoid lock-heavy or destructive statements in peak traffic windows.
- Support rolling deployments across old and new app versions.

## Review Workflow
1. Classify migration type:
- Additive schema
- Data backfill
- Rename/deprecation
- Destructive cleanup

2. Safety checks:
- Naming format `V{n}__description.sql`
- Index strategy for new query paths
- Null/default handling for new columns
- Foreign key and constraint impact

3. Rollout strategy:
- Expand and contract where needed
- Backfill approach and batching
- Runtime compatibility window

4. Rollback strategy:
- Reversible plan for each step
- Compensating actions when direct rollback is unsafe

5. Validation plan:
- Pre-deploy checks
- Post-deploy verification queries
- Alert thresholds for regressions

## Output
- Risk summary
- Required migration adjustments
- Rollout/rollback plan
- Verification commands/queries
