# Repository Hardening Checklist

This checklist implements the non-YAML controls that should accompany the workflows.

## 1) Branch and PR Protection
- Protect `main`:
  - Require pull request before merge
  - Require status checks: `CI`, `Dependency Review`, `CodeQL`, `DB Migration Check`
  - Require up-to-date branch before merge
  - Restrict direct pushes

## 2) Environment Protection (Production)
- Configure environment: `production`
- Require reviewers before deployment
- Restrict which branches can deploy (`main` and release tags)

## 3) Workflow Security
- Keep default `GITHUB_TOKEN` permissions read-only at repo level.
- In workflows, grant least privileges per job.
- Require pinned actions where your policy mandates immutable refs.

## 4) Secret and Supply-Chain Security
- Enable secret scanning and push protection.
- Enable Dependabot alerts and Dependabot security updates.
- Keep `.github/dependabot.yml` active for Maven and GitHub Actions updates.

## 5) Artifact and Audit Hygiene
- Set artifact retention policies appropriate for compliance.
- Keep workflow run history and release assets auditable.
- Route auto-created incident issues to on-call triage rotation.

## 6) OIDC Federation for Azure
- Use GitHub OIDC with Azure federated credentials.
- Do not store long-lived Azure credentials in repository secrets.
- Required secrets for current workflows:
  - `AZURE_CLIENT_ID`
  - `AZURE_TENANT_ID`
  - `AZURE_SUBSCRIPTION_ID`
- Required repo/environment variables:
  - `ACR_LOGIN_SERVER`
  - `AKS_RESOURCE_GROUP`
  - `AKS_CLUSTER_NAME`
  - `K8S_NAMESPACE`

## 7) Optional Runtime Verification Secret
- `SMOKE_TEST_URL` can be set as an environment secret for post-deploy checks.
