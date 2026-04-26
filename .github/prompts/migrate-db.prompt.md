---
agent: 'agent'
description: 'Design safe Flyway migrations with rollback and zero-downtime considerations'
---

Prepare a database migration strategy and scripts.

Inputs:
- Change request: ${input:change:schema/data changes required}
- Environment: ${input:env:dev, qa, prod}
- Downtime tolerance: ${input:downtime:none, low, maintenance-window}

Rules:
- Use Flyway naming: `V{n}__description.sql`.
- Avoid destructive operations without phased migration plan.
- Add indexes for heavy query paths.
- Preserve backward compatibility for rolling deployments.
- Include data backfill and validation checks when needed.

Output:
1. Migration plan (phased if needed)
2. SQL scripts
3. Rollback/mitigation strategy
4. Verification queries
5. Runtime risk notes
