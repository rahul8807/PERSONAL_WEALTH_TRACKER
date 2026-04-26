# Dependency Standards

## Tech Stack
- Language: Java 17
- Framework: Spring Boot 3.x
- Database: MySQL (Spring Data JPA + Hibernate)
- Build Tool: Maven
- Auth: Spring Security with JWT (issued after LDAP authentication)
- Validation: Jakarta Bean Validation (Hibernate Validator)
- Migrations: Flyway
- Testing: JUnit 5 + Mockito + Spring Boot Test
- Tracing: Micrometer Tracing + OpenTelemetry bridge (not Spring Cloud Sleuth)
- Logging: Logback + logstash-logback-encoder (structured JSON)
- Azure SDK: `com.azure.*` v2 only (never `com.microsoft.azure` v1)

## Maven Dependencies Reference
Use these exact coordinates. Do not substitute Azure SDK v1 equivalents.

```xml
<!-- Azure Identity & Key Vault -->
<dependency>
  <groupId>com.azure</groupId>
  <artifactId>azure-identity</artifactId>
</dependency>
<dependency>
  <groupId>com.azure</groupId>
  <artifactId>azure-security-keyvault-secrets</artifactId>
</dependency>

<!-- Azure Spring Cloud (v2) -->
<dependency>
  <groupId>com.azure.spring</groupId>
  <artifactId>spring-cloud-azure-starter</artifactId>
</dependency>

<!-- Azure Monitor / OpenTelemetry Exporter (v2) -->
<dependency>
  <groupId>com.azure</groupId>
  <artifactId>azure-monitor-opentelemetry-exporter</artifactId>
</dependency>

<!-- Micrometer Tracing (replaces Spring Cloud Sleuth in Boot 3.x) -->
<dependency>
  <groupId>io.micrometer</groupId>
  <artifactId>micrometer-tracing-bridge-otel</artifactId>
</dependency>
<dependency>
  <groupId>io.opentelemetry</groupId>
  <artifactId>opentelemetry-exporter-otlp</artifactId>
</dependency>

<!-- Structured Logging -->
<dependency>
  <groupId>net.logstash.logback</groupId>
  <artifactId>logstash-logback-encoder</artifactId>
  <version>7.4</version>
</dependency>

<!-- Spring Security + LDAP -->
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-security</artifactId>
</dependency>
<dependency>
  <groupId>org.springframework.ldap</groupId>
  <artifactId>spring-ldap-core</artifactId>
</dependency>

<!-- Actuator + Micrometer -->
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>
<dependency>
  <groupId>io.micrometer</groupId>
  <artifactId>micrometer-registry-otlp</artifactId>
</dependency>
```

## Avoid
- Do not use Azure SDK v1 (`com.microsoft.azure`).
- Do not use Spring Cloud Sleuth with Spring Boot 3.x.
