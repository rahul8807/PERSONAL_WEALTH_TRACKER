# Azure Runtime and Deployment

## AKS Platform Rules
- All services run on Azure Kubernetes Service (AKS).
- Use `azure` Spring profile for cloud config.
- Never hardcode resource names, namespaces, or cluster settings.

## Docker
- Base image: `eclipse-temurin:17-jre-alpine`.
- Expose port `8080`.
- Use multi-stage Dockerfile (Maven build -> JRE runtime).
- Add `HEALTHCHECK` for `/actuator/health`.
- Attach App Insights Java agent: `-javaagent:/app/applicationinsights-agent.jar`.
- Label images with app name, version, git SHA.

## Kubernetes Manifests (`/k8s/`)
- Use Deployment, Service, HorizontalPodAutoscaler, and PodDisruptionBudget.
- Always set resource requests/limits for cpu and memory.
- Configure probes:

```yaml
readinessProbe:
  httpGet:
    path: /actuator/health/readiness
    port: 8080
livenessProbe:
  httpGet:
    path: /actuator/health/liveness
    port: 8080
```

- Use ConfigMaps for non-sensitive config.
- Use Kubernetes Secrets backed by Azure Key Vault via CSI driver for sensitive values.
- Do not mount Azure credentials/secrets as plain env vars.
- Set `terminationGracePeriodSeconds: 60`.
- Add PodAntiAffinity to spread replicas.

## Azure Key Vault - Secrets and Hashing
- Store all sensitive values in Key Vault.
- Use `com.azure:azure-security-keyvault-secrets` and `com.azure:azure-identity`.
- Authenticate with Managed Identity using `DefaultAzureCredential`.
- Cache secrets at startup (`@PostConstruct`), do not fetch on every request.
- Secret naming: `finance-tracker-{env}-{secret-name}`.

### SecretClient Bean Pattern
```java
@Bean
public SecretClient secretClient(
        @Value("${azure.keyvault.uri}") String vaultUri) {
    return new SecretClientBuilder()
        .vaultUrl(vaultUri)
        .credential(new DefaultAzureCredentialBuilder().build())
        .buildClient();
}
```

### Password Hashing
- Keep BCrypt pepper in Key Vault: `finance-tracker-{env}-bcrypt-pepper`.
- Combine pepper with password before hashing.
- Never log pepper.
- Use BCrypt strength 12.

### MySQL Credentials
- Store `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` in Key Vault.
- Inject values through custom `DataSourceConfig`.
- Refresh credentials every 24h with `@Scheduled`.
- On refresh failure: keep cached values, alert App Insights, do not crash app.

## Azure-Specific Spring Boot Config

### `application-azure.properties`
Use placeholders only:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
azure.keyvault.uri=${AZURE_KEYVAULT_URI}
spring.ldap.urls=${LDAP_URL}
spring.ldap.base=${LDAP_BASE_DN}
```

### Health and Readiness
- Add custom `HealthIndicator` beans for Key Vault, LDAP, and MySQL connectivity.
- Expose detailed `/actuator/health` internally for Kubernetes probes.
- Suppress full details on public health endpoints.

### Graceful Shutdown
```properties
server.shutdown=graceful
spring.lifecycle.timeout-per-shutdown-phase=50s
```
- Drain in-flight requests before pod termination.

## Avoid
- Do not use `AzureCliCredential` or `VisualStudioCodeCredential` in production.
- Do not store Azure keys/connection strings in code or config files.
- Do not create manual base64 Kubernetes Secrets for sensitive data.
- Do not perform synchronous Key Vault calls after startup.
- Do not crash app or invalidate connection pools when secret rotation fails.
