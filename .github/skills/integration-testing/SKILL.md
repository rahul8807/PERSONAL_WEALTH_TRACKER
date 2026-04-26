---
name: integration-testing
description: Integration testing playbook for repositories, controllers, and transactional flows in Spring Boot.
license: MIT
---

# Integration Testing Skill

Use this skill for non-unit testing that validates real component collaboration.

## Objectives
- Verify repository queries and persistence behavior.
- Validate API/controller behavior with realistic wiring.
- Catch transaction, mapping, and configuration regressions.

## Standards
- Use `@DataJpaTest` for repository/custom query tests.
- Use `@WebMvcTest` + MockMvc for controller contracts.
- Use `@SpringBootTest` when full context collaboration is required.
- Integration test file naming: `*IT.java` or `*IntegrationTest.java`.

## Data and Environment
- Use deterministic fixtures/builders.
- Keep test data minimal but representative.
- Avoid hidden ordering dependence between tests.

## Output Template
1. Integration scope map
2. Test classes added/updated
3. Runtime dependencies (DB/container)
4. Known gaps
