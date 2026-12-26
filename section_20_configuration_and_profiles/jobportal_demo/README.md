# 🌍 Section 20 — Configuration & Profiles

This section shows how to run the same backend in different environments (DEV, QA, PROD) without changing code. It covers externalized configuration with `@Value` and `@PropertySource`, type-safe configuration with `@ConfigurationProperties`, profile-specific properties files, profile-based logging, and conditional bean creation with `@Profile`. The application also gains employer APIs for reviewing and updating job applications.

---

## 📚 Topics Covered

### ⚙️ Externalized Configuration
- Moving hard-coded values into properties files
- `@Value` with default values (`${key:default}`)
- Cache TTL and size read from properties in `CaffeineCacheConfig`
- A separate `jwt.properties` file loaded with `@PropertySource`
- JWT issuer, subject, and expiration read from properties
- Reading active profiles with `Environment.getActiveProfiles()`

### 🧩 `@ConfigurationProperties`
- Grouping related properties under one prefix (`app.cors`)
- `CorsProperties` class with typed fields
- Registering it with `@EnableConfigurationProperties`
- Using `CorsProperties` in `JobPortalSecurityConfig` instead of hard-coded CORS values

### 🌐 Profiles for DEV / QA / PROD
- `application.properties` as the default (DEV) configuration
- `application-qa.properties` and `application-prod.properties`
- Overriding only the values that change per environment
- Database settings from environment variables with defaults
- Activating a profile with `spring.profiles.active`

### 📝 Profile-Based Logging
- `<springProfile>` blocks in `logback.xml`
- `prod`: `ERROR` level, file only
- `qa`: `INFO` level, file only
- `default`: console and file

### 🔀 Conditional Bean Creation
- `@Profile("prod")` on `JobPortalUsernamePwdAuthenticationProvider` (checks the password)
- `@Profile("!prod")` on `JobPortalNonProdUsernamePwdAuthenticationProvider` (skips the password check for easier testing)
- Only one `AuthenticationProvider` bean is created for each environment

### 💼 Employer Job Applications
- Listing applications for a job with `findByJobIdOrderByAppliedAtAsc`
- Updating status and notes with the `JobApplication.updateStatusAndNotesById` named query and `@Modifying`
- `JobApplicationStatus` enum (`PENDING`, `IN_REVIEW`, `INTERVIEW`, `HIRED`, `REJECTED`)
- `UpdateJobApplicationDto` with validation
- Moving `mapToJobApplicationDto` to `ApplicationUtility` for reuse

---

## 🗂 Configuration Files

| File | Purpose |
|------|---------|
| `application.properties` | Default (DEV) settings, cache values, and CORS settings |
| `application-qa.properties` | QA database, cache TTLs, and CORS origins |
| `application-prod.properties` | PROD database, cache TTLs, CORS origins, and `show-sql=false` |
| `jwt.properties` | JWT issuer, subject, and expiration hours (DEV and PROD) |
| `logback.xml` | Logging per profile with `<springProfile>` |

---

## 🧪 Endpoints Implemented

| Endpoint | Method | Purpose |
|----------|--------|---------|
| `/api/jobs/applications/{jobId}/employer` | `GET` | Returns the applications for a job |
| `/api/jobs/applications/employer` | `PATCH` | Updates the status and notes of an application |

Both paths are added to the `employerPaths` bean of `PathsConfig`.

---

## 🎯 Learning Outcomes

After completing this section, you will be able to:

- Externalize configuration values with `@Value` and default values.
- Load a custom properties file with `@PropertySource`.
- Bind grouped properties to a class with `@ConfigurationProperties`.
- Create profile-specific properties files for DEV, QA, and PROD.
- Configure logging per environment with `<springProfile>`.
- Create beans only for specific environments with `@Profile`.
- Change application behavior based on the active profile.
- Update records with a named JPQL `UPDATE` query.

---

## 🛠 Technologies & Components

- Spring Boot
- `@Value`
- `@PropertySource`
- `@ConfigurationProperties`
- `@EnableConfigurationProperties`
- `@Profile`
- `Environment`
- Spring Profiles (`application-{profile}.properties`)
- Logback (`<springProfile>`)
- Spring Security (`AuthenticationProvider`, CORS)
- Spring Data JPA (`@NamedQuery`, `@Modifying`)
- Bean Validation (`@NotNull`, `@Valid`)

---

## 📌 Key Takeaways

- Configuration should live outside the code so each environment can change it.
- `@Value("${key:default}")` keeps the application working when a property is missing.
- `@ConfigurationProperties` is cleaner than many `@Value` fields for grouped settings.
- Profile files override only the keys they define; everything else comes from `application.properties`.
- Sensitive values such as database credentials should come from environment variables.
- `@Profile` lets you swap beans per environment without `if` statements.
- `!prod` means "every profile except prod".
- Logging can be noisy in DEV and minimal in PROD using `<springProfile>`.

---
