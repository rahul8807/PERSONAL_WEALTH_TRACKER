---
name: keyvault-secrets-audit
description: Audit secrets handling to ensure Key Vault usage, safe caching, and no plaintext leakage.
license: MIT
---

# Key Vault Secrets Audit

Use this skill when reviewing secret management and credential flows.

## Audit Goals
- Confirm sensitive values are stored and loaded from Azure Key Vault.
- Detect plaintext secrets in code/config/workflows.
- Verify secure rotation and failure handling.

## Checklist
1. Secret inventory:
- DB URL/username/password
- JWT signing secret
- LDAP bind password
- BCrypt pepper
- App Insights connection string/key

2. Acquisition pattern:
- `DefaultAzureCredential` usage for AKS managed identity
- `SecretClient` configured correctly
- Startup caching pattern (`@PostConstruct`) present

3. Runtime behavior:
- No per-request blocking secret fetches
- Rotation strategy and fallback behavior defined
- Failures alert but do not hard-crash app during rotation

4. Leakage checks:
- No secrets in `application*.properties` committed values
- No secrets in logs, exceptions, tests, or GitHub workflows

## Output
- Findings by severity
- Evidence locations
- Remediation actions
- Verification checklist
