# 💼 Section 17 — Mastering Transactions

This section explains how transactions work in Spring and how to use `@Transactional` correctly in the service layer. It covers read-only and read-write transactions, propagation and isolation levels, rollback rules, and common production pitfalls, together with modifying JPQL queries and dirty checking. Everything is applied to the Job Portal application through new admin APIs for managing companies, contact messages, and users.

---

## 📚 Topics Covered

### 🔄 Transaction Fundamentals
- What is a transaction?
- ACID properties
- Commit and rollback
- Why transactions belong in the service layer
- Spring's declarative transaction management

### 🏷 `@Transactional`
- How `@Transactional` works internally (proxies)
- Class-level vs method-level `@Transactional`
- `@Transactional(readOnly = true)` as the class default
- Overriding the default with `@Transactional` on write methods
- Read-only transactions and their performance benefits

### 🔀 Propagation & Isolation
- Propagation levels (`REQUIRED`, `REQUIRES_NEW`, and others)
- Joining an existing transaction vs starting a new one
- Isolation levels
- Dirty reads, non-repeatable reads, and phantom reads

### ↩️ Rollback Rules
- Default rollback on unchecked exceptions
- No rollback on checked exceptions by default
- `rollbackFor` and `noRollbackFor`

### ⚠️ Production Pitfalls
- Self-invocation bypassing the transactional proxy
- `@Transactional` on non-public methods
- Long-running transactions
- Swallowed exceptions that prevent rollback

### ✏️ Modifying Queries
- JPQL `UPDATE` queries
- `@Modifying`
- `clearAutomatically` and `flushAutomatically`
- Named `UPDATE` queries declared on the entity
- Returning the number of updated rows
- Updating audit columns (`updatedAt`, `updatedBy`) inside the query

### 🧠 Dirty Checking
- Managed entities inside a transaction
- Automatic updates without calling `save()`
- Persistence context and the end of the transaction

### 🏢 Admin APIs
- Creating, listing, updating, and deleting companies
- Validating `CompanyDto` with Bean Validation
- Closing contact messages with a modifying query
- Searching users by email
- Promoting a user to `ROLE_EMPLOYER`
- Assigning a company to an employer

---

## 🧪 Endpoints Implemented

| Endpoint | Method | Purpose |
|----------|--------|---------|
| `/api/companies/admin` | `POST` | Creates a company from a validated `CompanyDto` |
| `/api/companies/admin` | `GET` | Returns all companies without their jobs |
| `/api/companies/{id}/admin` | `PUT` | Updates company details with the `Company.updateCompanyDetails` named query |
| `/api/companies/{id}/admin` | `DELETE` | Deletes a company by id |
| `/api/contacts/{id}/status/admin` | `PATCH` | Closes a contact message with the `Contact.updateStatusById` named query |
| `/api/users/search/admin` | `GET` | Finds a user by email |
| `/api/users/{userId}/role/employer/admin` | `PATCH` | Promotes a user to `ROLE_EMPLOYER` |
| `/api/users/{userId}/company/{companyId}/admin` | `PATCH` | Assigns a company to an employer |

`CompanyServiceImpl`, `ContactServiceImpl`, and `UserServiceImpl` are annotated with `@Transactional(readOnly = true)` at class level, and every method that writes to the database overrides it with `@Transactional`.

`UserServiceImpl` changes the role and the company of a managed `JobPortalUser` without calling `save()`. Dirty checking writes the changes when the transaction commits.

---

## 🎯 Learning Outcomes

After completing this section, you will be able to:

- Explain what a transaction is and why it matters for data consistency.
- Describe how Spring applies `@Transactional` through proxies.
- Use a read-only transaction as the default and override it for write operations.
- Choose the right propagation and isolation level for a use case.
- Control which exceptions trigger a rollback.
- Avoid common `@Transactional` pitfalls such as self-invocation.
- Write JPQL `UPDATE` queries with `@Modifying`.
- Keep the persistence context in sync with `clearAutomatically` and `flushAutomatically`.
- Rely on dirty checking to update managed entities.
- Build validated admin APIs for companies, contact messages, and users.

---

## 🛠 Technologies & Components

- Spring Boot
- Spring Data JPA
- Hibernate
- Spring Transaction Management
- `@Transactional`
- `@Modifying`
- `@NamedQuery`
- `@Param`
- Bean Validation (`@NotBlank`, `@Min`, `@DecimalMin`, `@DecimalMax`)
- `@Valid`
- `@PostMapping`, `@PutMapping`, `@PatchMapping`, `@DeleteMapping`
- `BeanUtils`
- `ApplicationUtility`

---

## 📌 Key Takeaways

- A transaction groups several database operations so they either all succeed or all fail.
- `@Transactional` works through a Spring proxy, so calling a transactional method from the same class bypasses it.
- A class-level `@Transactional(readOnly = true)` is a safe default, and write methods override it with `@Transactional`.
- By default, Spring rolls back on unchecked exceptions and commits on checked exceptions.
- Propagation decides whether a method joins the current transaction or starts a new one.
- Isolation decides which changes from other transactions a transaction can see.
- An `UPDATE` or `DELETE` query in a repository needs `@Modifying` and an active transaction.
- `clearAutomatically` and `flushAutomatically` keep the persistence context consistent around a modifying query.
- Changes to a managed entity are saved automatically when the transaction commits, so `save()` is not needed.
- A modifying query returns the number of affected rows, which can be used to report success or failure.

---
