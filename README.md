<div align="center">

# 💼 Spring Job Portal

### A production-style Job Portal backend built step by step with Spring 7 & Spring Boot 4

<p>
  <img src="https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 25"/>
  <img src="https://img.shields.io/badge/Spring%20Boot-4.0.6-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot 4.0.6"/>
  <img src="https://img.shields.io/badge/Spring%20Security-JWT-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white" alt="Spring Security JWT"/>
  <img src="https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL"/>
</p>
<p>
  <img src="https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker"/>
  <img src="https://img.shields.io/badge/OpenTelemetry-000000?style=for-the-badge&logo=opentelemetry&logoColor=white" alt="OpenTelemetry"/>
  <img src="https://img.shields.io/badge/Grafana-F46800?style=for-the-badge&logo=grafana&logoColor=white" alt="Grafana"/>
  <img src="https://img.shields.io/badge/AWS-232F3E?style=for-the-badge&logo=amazonwebservices&logoColor=white" alt="AWS"/>
</p>

**23 sections · one project that grows with every section · from Spring Core to cloud deployment**

[Overview](#-overview) •
[Features](#-features) •
[Architecture](#-architecture) •
[Tech Stack](#-tech-stack) •
[Getting Started](#-getting-started) •
[API](#-api-overview) •
[Learning Roadmap](#-learning-roadmap)

</div>

---

## 📖 Overview

This repository documents my journey through the **Master Spring 7 and Spring Boot 4** course. Every section lives in its own folder, and each folder is a complete, runnable snapshot of the project at that point in the course.

- **Sections 1 – 4** are small standalone projects that build the foundations: Spring Core, beans, REST APIs, and Spring Boot essentials.
- **Sections 5 – 23** grow a single application, **`jobportal_demo`**, from a simple CRUD API into a secured, observable, cloud-ready backend.

Each section has its own `README.md` that explains the topics, the code changes, and the key takeaways of that section.

> [!TIP]
> To see the final version of the application, open **[`section_23_aws_deployment/jobportal_demo`](section_23_aws_deployment/jobportal_demo)**.
> To follow the learning path, start from **[Section 1](section_1_maven/demoMaven/README.md)** and move forward one folder at a time.

---

## ✨ Features

<table>
<tr>
<td width="50%" valign="top">

### 🔐 Security
- JWT authentication with a custom validation filter
- Role-based authorization: `ADMIN`, `EMPLOYER`, `JOB_SEEKER`
- CSRF protection with cookie-based tokens
- BCrypt password hashing
- CORS configured through `@ConfigurationProperties`

</td>
<td width="50%" valign="top">

### 💼 Job Portal Domain
- Companies and job postings
- Employer job management and application review
- Job seeker profiles with picture and resume uploads
- Saved jobs (bookmarks) and job applications
- Contact messages with sorting and pagination

</td>
</tr>
<tr>
<td width="50%" valign="top">

### ⚙️ Production-Ready APIs
- Global exception handling and request validation
- JPA auditing (`createdAt`, `createdBy`, …)
- API versioning and a global `/api` prefix
- OpenAPI / Swagger documentation
- Transactions, Caffeine caching, and batch fetching

</td>
<td width="50%" valign="top">

### 📡 Operations & Cloud
- DEV / QA / PROD profiles and externalized configuration
- Spring Boot Actuator on a separate management port
- Metrics, logs, and traces with OpenTelemetry & Micrometer
- Grafana LGTM stack with Docker Compose
- Executable JAR ready for AWS deployment

</td>
</tr>
</table>

---

## 🏗 Architecture

```mermaid
flowchart LR
    client["🖥️ Frontend<br/>(React · localhost:5173)"] --> sec

    subgraph app["☕ Spring Boot application"]
        direction LR
        sec["🔐 Security filter chain<br/>CORS · CSRF · JWT"] --> ctrl["🎮 REST controllers<br/>/api/** · versioned"]
        ctrl --> svc["⚙️ Services<br/>@Transactional · AOP"]
        svc --> cache[("⚡ Caffeine cache")]
        svc --> repo["🗄️ Spring Data JPA<br/>repositories"]
        ctrl --> http["🔗 HTTP service clients<br/>RestClient · @HttpExchange"]
    end

    repo --> db[("🐬 MySQL")]
    http --> ext["🌐 External REST APIs"]
    app -. "OTLP: traces · metrics · logs" .-> lgtm["📊 Grafana LGTM"]
```

The application uses a **package-by-feature** structure. Each business feature keeps its controller, DTOs, entity, repository, and service together:

<details>
<summary><b>📂 Package structure of the final application</b></summary>

```text
com.sami.jobportal_demo
├── aspects/      AOP: method logging, performance, validation, and auditing
├── audit/        JPA auditing (BaseEntity, AuditorAware)
├── auth/         Login and registration
├── cache/        Caffeine cache configuration
├── client/       HTTP service clients (RestClient, @HttpExchange)
├── company/      Companies
├── config/       Web configuration (API prefix and versioning)
├── constants/    Application constants
├── contact/      Contact messages
├── exception/    Global exception handling
├── job/          Jobs and job applications
├── logging/      Logging demo endpoint
├── otel/         OpenTelemetry Logback appender setup
├── security/     Security configuration, JWT filter, CORS, and paths
├── user/         Users, profiles, saved jobs, and applications
└── util/         Shared helpers
```

Each feature package follows the same layout:

```text
job/
├── controller/
├── dto/
├── entity/
├── repository/
└── service/
    └── impl/
```

</details>

---

## 🛠 Tech Stack

| Category | Technologies |
|----------|--------------|
| **Language** | Java 25 |
| **Framework** | Spring Framework 7, Spring Boot 4.0.6 |
| **Web** | Spring Web MVC, API versioning, Bean Validation |
| **Persistence** | Spring Data JPA, Hibernate, MySQL, H2 (early sections) |
| **Security** | Spring Security, JWT (`jjwt`), BCrypt, CSRF, CORS |
| **Performance** | Spring Cache, Caffeine, `@Transactional`, batch fetching |
| **Cross-cutting** | Spring AOP, SLF4J, Logback |
| **HTTP Clients** | `RestClient`, HTTP Service Clients (`@HttpExchange`) |
| **Observability** | Spring Boot Actuator, Micrometer, OpenTelemetry, Grafana LGTM |
| **Documentation** | springdoc-openapi, Swagger UI |
| **DevOps** | Docker, Docker Compose, Spring Boot Docker Compose support, AWS |
| **Tooling** | Maven (wrapper included), Lombok, Spring Boot DevTools |

---

## 🚀 Getting Started

### ✅ Prerequisites

- **Java 25**
- **Docker** (Docker Desktop or Docker Engine with Compose)
- No local Maven install needed: every project includes the Maven Wrapper

### ▶️ Run the final application

```bash
# 1. Clone the repository
git clone https://github.com/Sami-M99/spring-job-portal.git

# 2. Move to the latest section
cd spring-job-portal/section_23_aws_deployment/jobportal_demo

# 3. Run the application
./mvnw spring-boot:run
```

Thanks to **Spring Boot Docker Compose support**, `compose.yml` is started automatically. It runs **MySQL** and the **Grafana LGTM** stack, and stops them when the application shuts down.

The SQL scripts for the tables and the sample data are in `src/main/resources/sql/`.

> [!NOTE]
> Every section can be run the same way. Move into its project folder and run `./mvnw spring-boot:run` (on Windows: `mvnw.cmd spring-boot:run`).

### 🔗 Useful URLs

| Service | URL |
|---------|-----|
| 🌐 REST API | `http://localhost:8080/api` |
| 📖 Swagger UI | `http://localhost:8080/api/swagger-ui.html` |
| 🩺 Actuator | `http://localhost:9090/jobportal/actuator` |
| 📊 Grafana | `http://localhost:3000` |

### 🌍 Profiles

| Profile | How to activate | Purpose |
|---------|-----------------|---------|
| **default (dev)** | — | Local development with Docker Compose and full observability |
| **qa** | `SPRING_PROFILES_ACTIVE=qa` | QA environment settings |
| **prod** | `SPRING_PROFILES_ACTIVE=prod` | Cloud settings: password checks on, Docker Compose and OTLP export off |

### 📦 Build the deployable JAR

```bash
./mvnw clean package
java -jar target/jobportal-aws-deployment.jar --spring.profiles.active=prod
```

Database settings come from the environment: `DATABASE_HOST`, `DATABASE_PORT`, `DATABASE_NAME`, `DATABASE_USERNAME`, and `DATABASE_PASSWORD`.

---

## 🧪 API Overview

All endpoints are served under the `/api` prefix. The last part of each path shows who can call it:

| Suffix | Access |
|--------|--------|
| `/public` | 🌍 Everyone |
| `/jobseeker` | 🧑‍💼 `ROLE_JOB_SEEKER` |
| `/employer` | 🏢 `ROLE_EMPLOYER` |
| `/admin` | 🛡️ `ROLE_ADMIN` |

<details>
<summary><b>🌍 Public</b></summary>

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/auth/register/public` | Register a new job seeker |
| `POST` | `/api/auth/login/public` | Log in and receive a JWT |
| `GET` | `/api/csrf-token/public` | Get a CSRF token |
| `GET` | `/api/companies/public` | List companies with their jobs |
| `POST` | `/api/contacts/public` | Send a contact message |

</details>

<details>
<summary><b>🧑‍💼 Job Seeker</b></summary>

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` / `PUT` | `/api/users/profile/jobseeker` | Read, create, or update the profile (multipart upload) |
| `GET` | `/api/users/profile/picture/jobseeker` | Download the profile picture |
| `GET` | `/api/users/profile/resume/jobseeker` | Download the resume |
| `GET` | `/api/users/saved-jobs/jobseeker` | List saved jobs |
| `POST` / `DELETE` | `/api/users/saved-jobs/{jobId}/jobseeker` | Save or unsave a job |
| `GET` / `POST` | `/api/users/job-applications/jobseeker` | List or submit job applications |
| `DELETE` | `/api/users/job-applications/{jobId}/jobseeker` | Withdraw an application |

</details>

<details>
<summary><b>🏢 Employer</b></summary>

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` / `POST` | `/api/jobs/employer` | List or create the company's jobs |
| `PATCH` | `/api/jobs/{jobId}/status/employer` | Change a job's status |
| `GET` | `/api/jobs/applications/{jobId}/employer` | List applications for a job |
| `PATCH` | `/api/jobs/applications/employer` | Update an application's status and notes |

</details>

<details>
<summary><b>🛡️ Admin</b></summary>

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` / `POST` | `/api/companies/admin` | List or create companies |
| `PUT` / `DELETE` | `/api/companies/{id}/admin` | Update or delete a company |
| `GET` | `/api/contacts/admin` | List contact messages |
| `GET` | `/api/contacts/sort/admin` | List contact messages with sorting |
| `GET` | `/api/contacts/page/admin` | List contact messages with pagination |
| `PATCH` | `/api/contacts/{id}/status/admin` | Close a contact message |
| `GET` | `/api/users/search/admin` | Find a user by email |
| `PATCH` | `/api/users/{userId}/role/employer/admin` | Promote a user to employer |
| `PATCH` | `/api/users/{userId}/company/{companyId}/admin` | Assign an employer to a company |

</details>

> [!TIP]
> The full, interactive API documentation is available in **Swagger UI** while the application is running.

---

## 🗺 Learning Roadmap

### 🌱 Phase 1 — Spring & Spring Boot Foundations

| # | Section | What you learn |
|:-:|---------|----------------|
| 01 | [Spring Core & Maven](section_1_maven/demoMaven/README.md) | IoC, dependency injection, `ApplicationContext`, Maven fundamentals |
| 02 | [Spring Beans Deep Dive](section_2_spring_beans/demo/README.md) | Component scanning, wiring, bean lifecycle, scopes, stereotypes |
| 03 | [Spring Boot REST APIs](section_3_mastering_spring_boot_rest_api/backend_demo/README.md) | Controllers, request handling, HTTP fundamentals, `ResponseEntity` |
| 04 | [Spring Boot Essentials](section_4_h2/h2_demo/README.md) | Architecture styles, API versioning, logging, DevTools, H2 database |

### 🗄 Phase 2 — Data & Persistence

| # | Section | What you learn |
|:-:|---------|----------------|
| 05 | [Spring Data JPA](section_5_spring_data_jpa/jobportal_demo/README.md) | Entities, repositories, services, DTOs, Lombok, CORS |
| 06 | [Databases with Docker](section_6_docker/jobportal_demo/README.md) | MySQL containers, volumes, Docker Compose, Spring Boot integration |
| 07 | [Contact API Development](section_7_contact-us/jobportal_demo/README.md) | Building a full feature, Hibernate schema generation, API testing |
| 08 | [Production-Ready REST APIs](section_8_building_production_ready_rest_apis/jobportal_demo/README.md) | Exception handling, validation, auditing, Swagger, web bean scopes |
| 09 | [JPA Entity Relationships](section_9_jpa_relationships/jobportal_demo/README.md) | One-to-Many, Many-to-One, fetch strategies, cascading, orphan removal |

### 🔐 Phase 3 — Security

| # | Section | What you learn |
|:-:|---------|----------------|
| 10 | [Spring Security Essentials](section_10_spring_security_essentials/jobportal_demo/README.md) | Authentication flow, security filters, authentication components |
| 11 | [Authentication: Passwords to JWT](section_11_authentication/jobportal_demo/README.md) | `PasswordEncoder`, user management, JWT generation and validation |
| 12 | [CSRF Protection](section_12_csrf_protection_and_authentication/jobportal_demo/README.md) | CSRF tokens, secure session authentication, React integration |

### 🧩 Phase 4 — Cross-Cutting Concerns & Advanced Data Access

| # | Section | What you learn |
|:-:|---------|----------------|
| 13 | [Logging](section_13_logging/jobportal_demo/README.md) | SLF4J, Logback, file logging, log rotation, structured logging |
| 14 | [Aspect-Oriented Programming](section_14_aop/jobportal_demo/README.md) | Aspects, pointcuts, advice types, performance logging, auditing |
| 15 | [Advanced JPA Queries](section_15_advanced_jpa_queries/jobportal_demo/README.md) | JPQL, native and named queries, the N+1 problem, batch fetching |
| 16 | [Authorization, Sorting & Pagination](section_16_authorization_sorting_and_pagination/jobportal_demo/README.md) | Roles vs authorities, securing APIs, sorting, pagination |
| 17 | [Transactions](section_17_transactions/jobportal_demo/README.md) | `@Transactional`, read-only transactions, modifying queries, dirty checking |
| 18 | [Caching](section_18_caching/jobportal_demo/README.md) | `@Cacheable`, `@CacheEvict`, TTL caching, Caffeine |

### 🚀 Phase 5 — Real Features, Operations & Cloud

| # | Section | What you learn |
|:-:|---------|----------------|
| 19 | [Real Feature Development](section_19_real_feature_development/jobportal_demo/README.md) | Profiles, file uploads, saved jobs, job applications, Many-to-Many |
| 20 | [Configuration & Profiles](section_20_configuration_and_profiles/jobportal_demo/README.md) | `@Value`, `@ConfigurationProperties`, DEV/QA/PROD profiles, `@Profile` |
| 21 | [Observability](section_21_observability/jobportal_demo/README.md) | Actuator, metrics, logs, traces, OpenTelemetry, Grafana LGTM |
| 22 | [Consuming REST APIs](section_22_consuming_rest_apis/jobportal_demo/README.md) | `RestClient`, HTTP Service Clients, `@HttpExchange`, client groups |
| 23 | [AWS Deployment](section_23_aws_deployment/jobportal_demo/README.md) | Executable JAR, cloud-ready `prod` profile, environment variables |

---

## 📁 Repository Structure

```text
spring-job-portal/
├── section_1_maven/demoMaven/                  ← standalone foundation projects
├── section_2_spring_beans/demo/
├── section_3_mastering_spring_boot_rest_api/backend_demo/
├── section_4_h2/h2_demo/
├── section_5_spring_data_jpa/jobportal_demo/   ← the Job Portal application starts here
├── section_6_docker/jobportal_demo/
├── ...
└── section_23_aws_deployment/jobportal_demo/   ← final version of the application
```

Every project folder contains:

```text
jobportal_demo/
├── src/main/java/      Application source code
├── src/main/resources/ Configuration, SQL scripts, and Logback setup
├── compose.yml         Local infrastructure (MySQL, Grafana LGTM)
├── pom.xml             Maven build
├── mvnw / mvnw.cmd     Maven Wrapper
└── README.md           What this section covers
```

---

## 🙏 Acknowledgments

This project follows the **Master Spring 7 and Spring Boot 4** course by **EazyBytes**. The code is adapted to my own package-by-feature structure (`com.sami.jobportal_demo`).

---

<div align="center">

### 👨‍💻 Author

**Sami** · [GitHub @Sami-M99](https://github.com/Sami-M99)

⭐ If this repository helps you learn Spring Boot, consider giving it a star!

</div>
