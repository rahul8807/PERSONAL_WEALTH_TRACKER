---
agent: 'agent'
description: 'Generate a structured changelog from commits, PRs, and issue references'
---

Create a changelog entry for this repository.

Inputs:
- Release tag or version: ${input:version:for example v1.8.0}
- Commit range: ${input:range:for example v1.7.0..v1.8.0}
- Audience: ${input:audience:internal, external, or both}
- Include breaking changes section: ${input:breaking:yes or no}

Requirements:
- Follow Conventional Commit style grouping when possible: feat, fix, perf, refactor, chore, docs, test.
- Include a short summary first.
- Mention notable bug fixes, security fixes, and dependency updates.
- If a change is breaking, add migration guidance.
- Exclude noise-only commits (formatting-only or trivial rename-only) unless explicitly important.

Output format:
1. Summary
2. Breaking Changes (optional)
3. Added
4. Changed
5. Fixed
6. Security
7. Dependencies
8. Migration Notes (if needed)

If commit messages are unclear, infer from code diff context and label the inference.
