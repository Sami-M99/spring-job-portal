# 📡 Section 21 — Production-Ready Observability

This section makes the backend observable in the same way production systems are monitored. It covers Spring Boot Actuator for health, info, and management endpoints, and the three pillars of observability: metrics, logs, and traces. Telemetry is exported with OpenTelemetry and Micrometer to a local Grafana LGTM stack (Loki, Grafana, Tempo, Mimir) running in Docker Compose. Error responses now include a `traceId`, so a failing request can be found in the tracing backend.

---

## 📚 Topics Covered

### 🩺 Spring Boot Actuator
- `spring-boot-starter-actuator`
- Built-in endpoints: `health`, `info`, `metrics`, `env`, `configprops`, `beans`, `loggers`, `shutdown`
- Exposing endpoints with `management.endpoints.web.exposure.include`
- Custom base path (`/jobportal/actuator`)
- Running management endpoints on a separate port (`9090`)
- Showing health details and property values
- Building the `info` endpoint from `info.*` properties
- Enabling the `shutdown` endpoint
- Allowing actuator paths in Spring Security and ignoring CSRF for them

### 📊 Metrics, Logs & Traces
- The three pillars of observability
- Metrics with Micrometer, exported over OTLP every 10 seconds
- Distributed tracing with `traceId` and `spanId`
- Sampling probability (`management.tracing.sampling.probability`)
- Exporting logs over OTLP

### 🔭 OpenTelemetry & Micrometer
- `spring-boot-starter-opentelemetry`
- OTLP endpoints for metrics, traces, and logs (`http://localhost:4318`)
- `opentelemetry-logback-appender-1.0`
- `OpenTelemetryAppenderInitializer` that installs the appender at startup
- Micrometer `Tracer` and `TraceContext` for reading the current `traceId`

### 📝 Trace-Aware Logging
- Renaming `logback.xml` to `logback-spring.xml` so `<springProfile>` is processed by Spring Boot
- Adding `traceId` and `spanId` to the console log pattern with `%X{...}`
- Adding the `OTEL` appender to every profile

### 🐳 Grafana LGTM Stack
- `grafana/otel-lgtm` image in `compose.yml`
- Grafana UI on port `3000`
- OTLP gRPC on port `4317` and OTLP HTTP on port `4318`
- Viewing metrics, logs, and traces in one place

### ⚠️ Trace IDs in Error Responses
- New `traceId` field in `ErrorResponseDto`
- `GlobalExceptionHandler` reads the current trace with `Tracer`
- Using the `traceId` from an error response to find the request trace

---

## 🧪 Actuator Endpoints

| Endpoint | Purpose |
|----------|---------|
| `http://localhost:9090/jobportal/actuator` | Lists all exposed actuator endpoints |
| `/jobportal/actuator/health` | Application health with details |
| `/jobportal/actuator/info` | Application and developer info |
| `/jobportal/actuator/metrics` | Available metrics |
| `/jobportal/actuator/env` | Environment properties with values |
| `/jobportal/actuator/configprops` | `@ConfigurationProperties` beans with values |
| `/jobportal/actuator/loggers` | View and change log levels at runtime |
| `/jobportal/actuator/shutdown` | Shuts down the application (`POST`) |

---

## 🐳 Observability Services

| Service | Port | Purpose |
|---------|------|---------|
| Grafana | `3000` | Dashboards for metrics, logs, and traces |
| OTLP gRPC | `4317` | Receives telemetry over gRPC |
| OTLP HTTP | `4318` | Receives metrics, traces, and logs from the application |

---

## 🎯 Learning Outcomes

After completing this section, you will be able to:

- Add Spring Boot Actuator and expose its endpoints safely.
- Customize the actuator base path, port, and `info` details.
- Explain the difference between metrics, logs, and traces.
- Export metrics, logs, and traces with OpenTelemetry over OTLP.
- Run the Grafana LGTM stack with Docker Compose.
- Add `traceId` and `spanId` to log output.
- Return the `traceId` in error responses to speed up debugging.
- Use `logback-spring.xml` to get Spring profile support in logging.

---

## 🛠 Technologies & Components

- Spring Boot Actuator
- OpenTelemetry (`spring-boot-starter-opentelemetry`)
- OpenTelemetry Logback Appender
- Micrometer Metrics
- Micrometer Tracing (`Tracer`, `TraceContext`)
- OTLP
- Grafana LGTM (Loki, Grafana, Tempo, Mimir)
- Docker Compose
- Logback (`logback-spring.xml`, MDC `%X{traceId}`)
- Spring Security (actuator paths, CSRF ignoring)

---

## 📌 Key Takeaways

- Actuator gives health, metrics, and management endpoints without writing code.
- Running actuator on a separate port and path keeps it away from the public API.
- Exposing every endpoint with `*` is fine locally, but production should expose only what is needed.
- Metrics show trends, logs show details, and traces show the path of one request.
- OpenTelemetry is a vendor-neutral standard for sending telemetry to any backend.
- A `traceId` links all logs and spans of a single request.
- Returning the `traceId` in error responses lets support teams find the exact failing request.
- `<springProfile>` works only in `logback-spring.xml`, not in `logback.xml`.

---
