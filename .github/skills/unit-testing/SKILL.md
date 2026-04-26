---
name: unit-testing
description: Specialized unit-testing guidance for Spring Boot business logic using JUnit 5 and Mockito.
license: MIT
---

# Unit Testing Skill

Use this skill when implementing or reviewing Java unit tests.

## Objectives
- Validate business rules in isolation.
- Keep tests fast, deterministic, and readable.
- Prevent regressions in service-layer behavior.

## Standards
- Frameworks: JUnit 5 + Mockito.
- Test naming: `methodName_stateUnderTest_expectedBehavior`.
- Mock dependencies; avoid DB/network dependencies in unit tests.
- Assert both success and failure paths.
- Verify interactions only when behaviorally meaningful.

## Coverage Checklist
- Happy path
- Invalid input and validation failure
- Domain rule violation
- Exception mapping and message quality
- Boundary values and null handling

## Output Template
1. Test scenarios
2. Test implementation
3. Missing cases / residual risk
