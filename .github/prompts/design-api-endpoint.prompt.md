---
agent: 'agent'
description: 'Design a REST endpoint contract with versioning, validation, and error model'
---

Design or refine an API endpoint for this service.

Inputs:
- Resource goal: ${input:resource:what this endpoint manages}
- Operation: ${input:operation:create, read, update, delete, list, custom action}
- Version target: ${input:version:v1 or v2}

Design requirements:
- Base path pattern: `/api/{version}`.
- Use consistent `ApiResponse<T>` envelope.
- Define request/response DTOs and validation rules.
- Define pagination and sorting behavior for list endpoints.
- Include status codes and error payload examples.
- Highlight backward compatibility implications.

Output:
1. Endpoint definition
2. Request schema
3. Response schema
4. Validation and error cases
5. Security/authorization notes
6. Example curl requests
