---
agent: 'agent'
description: 'Run a backend-focused security review for Spring Boot, JWT, LDAP, Key Vault, and AKS'
---

Perform a security review for this repository.

Inputs:
- Scope path(s): ${input:scope:for example src/main/java, k8s, .github/workflows}
- Depth: ${input:depth:quick, standard, deep}
- Threat focus: ${input:focus:auth, secrets, API abuse, infra, all}

Project-specific constraints to enforce:
- Java 17, Spring Boot 3.x.
- JWT after LDAP authentication.
- Secrets must come from Azure Key Vault.
- AKS deployment model.
- Azure SDK v2 only (`com.azure.*`).

Review checklist:
- Authentication and authorization flaws (IDOR, privilege escalation, missing ownership checks).
- Token handling issues (expiry, signature, refresh token handling, cookie flags).
- Secret exposure risks in code/config/logs/workflows.
- Input validation, deserialization, injection, and SSRF risk areas.
- Dependency and supply-chain risk indicators.
- Kubernetes and CI/CD misconfiguration risks.

Output format:
1. Findings (Critical/High/Medium/Low)
2. Evidence (file paths and relevant snippets)
3. Exploit scenario
4. Recommended fix
5. Verification steps
6. Residual risk

Prioritize actionable fixes over theory.
