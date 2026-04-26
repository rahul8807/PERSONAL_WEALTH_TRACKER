---
agent: 'agent'
description: 'Design and generate integration tests using Spring Boot test slices and realistic data flows'
---

Create integration tests for this Spring Boot backend.

Inputs:
- Scope: ${input:scope:repository, controller, end-to-end API slice}
- Target components: ${input:targets:classes or endpoints}
- Database mode: ${input:db:mysql, testcontainer, in-memory}

Rules:
- Prefer `@DataJpaTest` for repository query validation.
- Use `@SpringBootTest` or `@WebMvcTest` as appropriate for API flow checks.
- Validate persistence behavior, transactions, and error handling.
- Use naming `*IT.java` or `*IntegrationTest.java` so CI auto-detects.

Output:
1. Integration test plan
2. Test class implementations
3. Required test data/setup
4. Known limitations
