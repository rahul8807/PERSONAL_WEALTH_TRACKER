---
name: api-contract-review
description: Review and improve REST API contracts for consistency, backward compatibility, and validation quality.
license: MIT
---

# API Contract Review

Use this skill for endpoint design and review in this repository.

## Standards
- Base path `/api/v1` unless explicitly introducing `/api/v2`.
- Use `ResponseEntity<ApiResponse<T>>` envelope.
- DTOs only at API boundary.
- Pagination with `page`, `size`, `sort` where applicable.

## Review Steps
1. Validate endpoint semantics:
- URI naming and resource orientation
- HTTP method correctness
- Status codes and idempotency

2. Validate request/response models:
- Required vs optional fields
- Bean validation constraints
- Error payload consistency

3. Check compatibility:
- Breaking changes identified?
- Optional additive changes preferred in v1.
- Migration notes for version jumps.

4. Security and ownership:
- Authentication required where expected
- User ownership checks not bypassable
- No sensitive data leakage in responses

5. Documentation quality:
- Example request/response
- Error examples for 400/403/404/409/500

## Output
- Contract issues by severity
- Proposed endpoint/DTO adjustments
- Compatibility verdict (safe/needs v2)
