# 🔄 Section 14 — Aspect-Oriented Programming (AOP)

This section introduces Aspect-Oriented Programming in Spring and shows how to move cross-cutting concerns out of the business code. It covers the core AOP concepts, pointcut expressions, the main advice types, and the `JoinPoint` API, then applies them to the Job Portal application for method logging, performance measurement, registration validation, login auditing, and centralized exception auditing.

---

## 📚 Topics Covered

### 🧠 AOP Fundamentals
- What is Aspect-Oriented Programming?
- Cross-cutting concerns
- Logging, auditing, validation, and performance monitoring
- Code tangling and code scattering
- Separating cross-cutting logic from business logic
- AOP vs duplicating code in every method

### 🧩 Core AOP Concepts
- Aspect
- Advice
- Pointcut
- Join Point
- Target object
- Proxy
- Weaving

### 🎯 Pointcut Expressions
- `execution(...)` designator
- Return type, package, class, and method patterns
- Wildcards: `*` and `..`
- Matching every method in the application
- Matching one specific controller method
- `@annotation(...)` designator
- Custom marker annotation (`@LogAspect`)

### ⏱ Advice Types
- `@Around`
- `@Before`
- `@AfterReturning`
- `@AfterThrowing`
- Choosing the right advice for each use case
- Stopping method execution by throwing an exception from `@Before`

### 🔍 JoinPoint API
- `JoinPoint`
- `ProceedingJoinPoint`
- `proceed()`
- `getSignature()`
- `getArgs()`
- Accessing the returned value with `returning`
- Accessing the thrown exception with `throwing`

### 📝 Logging & Performance Monitoring
- Logging method entry and exit
- Logging method arguments
- Measuring execution time
- Risks of logging sensitive arguments

### 🛡️ Validation & Auditing with AOP
- Validating registration requests before the controller runs
- Compromised password check
- Duplicate email and mobile number check
- Custom `RegistrationValidationException`
- Returning validation errors through `GlobalExceptionHandler`
- Auditing successful logins
- Auditing exceptions across the application

---

## 🧪 Aspects Implemented

| Component | Advice | Applies To | Purpose |
|-----------|--------|------------|---------|
| `LoggingAndPerformanceAspect` | `@Around` | Every method in `com.sami.jobportal_demo` | Logs method entry, arguments, and execution time |
| `RegisterValidationAspect` | `@Before` | `AuthController.registerUser(..)` | Rejects compromised passwords and already registered emails or mobile numbers |
| `LoginSuccessAuditAspect` | `@AfterReturning` | `AuthController.apiLogin(..)` | Logs the user and role after a successful login |
| `ExceptionAuditAspect` | `@AfterThrowing` | Every method in `com.sami.jobportal_demo` | Logs the method, arguments, exception type, and message |
| `@LogAspect` | — | Methods annotated with it | Marker annotation for `@annotation(...)` pointcuts |

All aspects live in the `aspects` package. With the registration checks moved into `RegisterValidationAspect`, `AuthController.registerUser` contains only the logic that creates the user.

---

## 🎯 Learning Outcomes

After completing this section, you will be able to:

- Explain what cross-cutting concerns are and why AOP is used to handle them.
- Describe the role of aspects, advice, pointcuts, and join points.
- Create aspects using `@Aspect` and `@Component`.
- Write pointcut expressions with `execution(...)` and `@annotation(...)`.
- Choose between `@Around`, `@Before`, `@AfterReturning`, and `@AfterThrowing`.
- Read method names, arguments, return values, and exceptions inside an advice.
- Measure method execution time with `@Around`.
- Move validation logic out of a controller into a `@Before` advice.
- Audit successful logins and exceptions without changing business code.
- Target specific methods with a custom annotation.

---

## 🛠 Technologies & Components

- Spring Boot
- Spring AOP
- AspectJ annotations
- `@Aspect`
- `@Around`
- `@Before`
- `@AfterReturning`
- `@AfterThrowing`
- `JoinPoint`
- `ProceedingJoinPoint`
- Custom annotation (`@LogAspect`)
- Lombok (`@Slf4j`)
- `CompromisedPasswordChecker`
- `GlobalExceptionHandler`

---

## 📌 Key Takeaways

- AOP keeps cross-cutting concerns such as logging, auditing, and validation out of business code.
- An aspect combines the pointcut (where the logic runs) with the advice (what the logic does).
- `@Around` is the most powerful advice because it controls when, and whether, the target method runs.
- `@Before` can stop a method from executing by throwing an exception.
- `@AfterReturning` runs only when the method completes successfully and can read its return value.
- `@AfterThrowing` runs only when the method throws an exception and can read that exception.
- A broad pointcut such as `execution(* com.sami.jobportal_demo..*.*(..))` applies an aspect to the whole application.
- A custom annotation with `@annotation(...)` applies an aspect only to selected methods.
- Method arguments may contain passwords or other sensitive data, so log them with care.
- Aspects work together with `GlobalExceptionHandler` to return consistent error responses.

---
