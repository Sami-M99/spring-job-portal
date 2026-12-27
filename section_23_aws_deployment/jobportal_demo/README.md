# ☁️ Section 23 — AWS Deployment

This section prepares the job portal backend for deployment to AWS. The application is packaged as a single executable JAR with a fixed name. The `prod` profile is set up for a cloud environment: it reads the database connection from environment variables, turns off Docker Compose support, and stops exporting traces, metrics, and logs to the local Grafana LGTM stack.

---

## 📚 Topics Covered

### 📦 Packaging the Application
- `<finalName>` in the Maven `<build>` section
- Building the JAR with `./mvnw clean package`
- A predictable artifact name: `target/jobportal-aws-deployment.jar`
- Running the JAR with `java -jar`

### ⚙️ Production Profile for the Cloud
- Activating the `prod` profile with `SPRING_PROFILES_ACTIVE=prod`
- Database connection from environment variables (`DATABASE_HOST`, `DATABASE_PORT`, `DATABASE_NAME`, `DATABASE_USERNAME`, `DATABASE_PASSWORD`)
- Disabling Spring Boot Docker Compose support with `spring.docker.compose.enabled=false`

### 🔕 Disabling Observability Export in Production
- `management.tracing.sampling.probability=0.0`
- `management.tracing.export.enabled=false`
- `management.otlp.metrics.export.enabled=false`
- `management.logging.export.otlp.enabled=false`
- Why the local OTLP endpoints (`localhost:4317` / `localhost:4318`) are not available on the server

---

## 🧾 Configuration Changes

| File | Change | Purpose |
|------|--------|---------|
| `pom.xml` | `<finalName>jobportal-aws-deployment</finalName>` | Gives the built JAR a fixed name for deployment |
| `application-prod.properties` | `spring.docker.compose.enabled=false` | The server has no Docker Compose; the database is external |
| `application-prod.properties` | `management.tracing.sampling.probability=0.0` | Stops sampling traces |
| `application-prod.properties` | `management.tracing.export.enabled=false` | Stops exporting traces |
| `application-prod.properties` | `management.otlp.metrics.export.enabled=false` | Stops exporting metrics over OTLP |
| `application-prod.properties` | `management.logging.export.otlp.enabled=false` | Stops exporting logs over OTLP |

---

## 🔐 Environment Variables

| Variable | Default | Purpose |
|----------|---------|---------|
| `SPRING_PROFILES_ACTIVE` | — | Set to `prod` on the server |
| `DATABASE_HOST` | `localhost` | MySQL host |
| `DATABASE_PORT` | `3306` | MySQL port |
| `DATABASE_NAME` | `jobportal` | Database name |
| `DATABASE_USERNAME` | `root` | Database user |
| `DATABASE_PASSWORD` | `root` | Database password |

---

## 🎯 Learning Outcomes

After completing this section, you will be able to:

- Package a Spring Boot application as an executable JAR with a fixed name.
- Prepare a production profile for a cloud environment.
- Pass database settings to the application through environment variables.
- Turn off Docker Compose support when the database runs outside Docker.
- Turn off trace, metric, and log export when no OTLP collector is available.
- Deploy the backend to AWS with the `prod` profile active.

---

## 🛠 Technologies & Components

- Spring Boot
- Maven (`finalName`, `package`)
- Executable JAR
- Spring Profiles (`prod`)
- Environment variables
- MySQL
- Spring Boot Actuator and OpenTelemetry settings
- AWS

---

## 📌 Key Takeaways

- A fixed JAR name makes deployment steps and scripts simpler.
- Production settings belong in `application-prod.properties`, not in code.
- Secrets and connection details should come from environment variables.
- Docker Compose support is for local development only.
- Observability export should be turned off when there is no collector to receive it.
- The same build runs locally and in the cloud; only the active profile and environment change.

---
