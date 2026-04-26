---
name: test-strategy
description: Build targeted test strategy for services, repositories, and controllers with clear risk-based coverage.
license: MIT
---

# Test Strategy Builder

Use this skill to design and prioritize tests for code changes.

## Defaults for This Project
- Unit tests: service layer with Mockito.
- Repository tests: `@DataJpaTest` for custom query behavior.
- Controller tests: `@WebMvcTest` + MockMvc.
- Include happy path and error path coverage.

## Process
1. Map changed behavior:
- Business rules modified
- Security/ownership checks modified
- Data access/migration changes

2. Define coverage tiers:
- Critical path tests (must-have)
- Regression tests (high value)
- Nice-to-have edge tests

3. Build test matrix:
- Method under test
- Scenario
- Expected outcome
- Test type

4. Validate non-functional concerns:
- Timezone/date boundary handling
- Monetary precision behavior
- Transactional consistency

5. Report gaps:
- Untested risk areas and potential impact

## Output
- Prioritized test plan
- Concrete test case list
- Suggested class/method names following:
  `methodName_stateUnderTest_expectedBehavior`
