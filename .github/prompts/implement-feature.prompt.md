---
agent: 'agent'
description: 'Implement a backend feature with DTO-first API design and service-layer ownership checks'
---

Implement a new feature end-to-end in this Spring Boot backend.

Inputs:
- Feature request: ${input:feature:describe business goal}
- API surface: ${input:api:endpoints, methods, payloads}
- Constraints: ${input:constraints:performance, backward compatibility, deadlines}

Engineering rules:
- Use layered architecture (controller/service/repository).
- Use DTOs at API boundaries, never return entities directly.
- Add validation annotations and global error mapping.
- Add user ownership checks in service layer.
- Add/adjust Flyway migrations when schema changes are needed.
- Keep v1 contracts backward compatible unless explicitly told to create v2.

Deliverables:
1. Change plan
2. Code changes with file list
3. Test updates (unit + integration where appropriate)
4. Example request/response
5. Risk notes and rollback plan
