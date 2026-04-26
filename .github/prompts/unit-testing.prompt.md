---
agent: 'agent'
description: 'Generate high-quality unit tests for Spring Boot service and utility layers'
---

Generate unit tests for the target Java classes.

Inputs:
- Target classes/files: ${input:targets:for example TransactionService, BudgetService}
- Mocking depth: ${input:mocking:light, standard, heavy}
- Priority paths: ${input:paths:happy, edge, failure, all}

Rules:
- Use JUnit 5 + Mockito.
- Focus on service-layer behavior and business rules.
- Verify exception paths and validation failures.
- Avoid integration dependencies (DB, network, filesystem) in unit tests.
- Use naming format: `methodName_stateUnderTest_expectedBehavior`.

Output:
1. Test plan
2. Generated/updated test classes
3. Coverage gaps and next tests
