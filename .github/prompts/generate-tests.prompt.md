---
agent: 'agent'
description: 'Generate focused tests for services, repositories, and controllers with clear coverage goals'
---

Create a test plan and tests for a specific code change.

Inputs:
- Target files/classes: ${input:targets:list files or classes}
- Test depth: ${input:depth:smoke, standard, exhaustive}
- Priority: ${input:priority:business-critical, normal, low}

Testing standards:
- Service unit tests with Mockito.
- Repository query tests with `@DataJpaTest` when custom queries exist.
- Controller tests with `@WebMvcTest` + MockMvc.
- Include happy path and key error path coverage.
- Use naming pattern: `methodName_stateUnderTest_expectedBehavior`.

Output:
1. Coverage matrix
2. Proposed test cases
3. Generated/updated test code
4. Remaining gaps and risk level
