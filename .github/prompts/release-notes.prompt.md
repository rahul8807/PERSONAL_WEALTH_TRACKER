---
agent: 'agent'
description: 'Draft customer-facing release notes from technical changes'
---

Write release notes for a personal finance tracker backend release.

Inputs:
- Version: ${input:version:for example v1.8.0}
- Release date: ${input:date:YYYY-MM-DD}
- Target audience: ${input:audience:customers, support, engineering, mixed}
- Tone: ${input:tone:neutral, concise, detailed, marketing-light}

Rules:
- Explain impact in user terms first, technical details second.
- Call out any API contract changes explicitly.
- Include rollout risks and known limitations.
- Mention security/privacy improvements without exposing sensitive internals.
- If no breaking change exists, explicitly state that.

Output sections:
1. What is new
2. Improvements
3. Fixes
4. Security and reliability
5. API and integration notes
6. Known issues
7. Upgrade notes

Keep wording clear and non-hyped.
