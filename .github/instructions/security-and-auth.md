# Security and Auth

## Core Security Rules
- All endpoints require authentication except `/api/v1/auth/**`.
- Use JWT Bearer tokens for stateless auth (issued after LDAP auth).
- Scope access by authenticated userId; users must never access other users' data.
- Hash passwords with `BCryptPasswordEncoder` (strength 12) and a Key Vault pepper.
- Never log passwords, tokens, or sensitive financial data.

## Error Handling
- Use one `GlobalExceptionHandler` with `@RestControllerAdvice`.
- Exception mappings:
  - `ResourceNotFoundException` -> 404
  - `DuplicateResourceException` -> 409
  - `ValidationException` / `MethodArgumentNotValidException` -> 400
  - `AccessDeniedException` -> 403
  - generic `Exception` -> 500
- Error response format:

```json
{
  "success": false,
  "error": "Resource not found",
  "details": ["Transaction with id 42 not found"],
  "timestamp": "2024-01-01T00:00:00Z"
}
```

## Azure AD + LDAP Integration
- Use Spring Security with Azure AD LDAP.
- Source LDAP URL/base DN/bind credentials from Key Vault.
- LDAP bind secret name: `finance-tracker-{env}-ldap-bind-password`.

### LDAP Configuration
- Use a custom `LdapAuthenticationProvider` bean.
- Group mapping:
  - `CN=finance-admins` -> `ROLE_ADMIN`
  - `CN=finance-users` -> `ROLE_USER`
  - `CN=finance-readonly` -> `ROLE_READONLY`
- Cache LDAP auth results for 5 minutes.
- Always use LDAPS (`636`), never plain LDAP (`389`).
- LDAP connection timeout: 5s, read timeout: 10s.
- If LDAP is unreachable, deny auth; do not silently fall back to DB auth.

### JWT After LDAP
- Issue short-lived access token (15 min) and refresh token (8 hours, HttpOnly cookie).
- Sign JWT with HMAC-SHA256 using Key Vault secret.
- Include claims: `sub`, `email`, `roles`, `azureOid`, `iat`, `exp`.
- Validate Azure OID on every request.

## Avoid
- Do not use removed/deprecated Spring Security config APIs.
- Do not use `WebSecurityConfigurerAdapter`.
- Do not configure `ldap://`; use `ldaps://`.
