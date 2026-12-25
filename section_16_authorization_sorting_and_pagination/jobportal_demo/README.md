# 🔒 Section 16 — Authorization, Sorting & Pagination

This section moves from authentication to authorization and shows how to control what an authenticated user is allowed to do. It covers roles and authorities, role-based protection of API endpoints, and custom access denied responses, then adds sorting and pagination with Spring Data JPA. Everything is applied to the Job Portal application through a set of admin endpoints for managing contact messages.

---

## 📚 Topics Covered

### 🔐 Authentication vs Authorization
- Authentication vs authorization
- Who the user is vs what the user can do
- `401 Unauthorized` vs `403 Forbidden`
- Role-based access control

### 👥 Roles vs Authorities
- `GrantedAuthority`
- Roles vs authorities
- The `ROLE_` prefix
- `hasRole()` vs `hasAuthority()`
- Carrying roles in the JWT `roles` claim
- Rebuilding authorities from the token on every request

### 🚧 Securing APIs
- Public, secured, and admin paths in `PathsConfig`
- `permitAll()`
- `authenticated()`
- `hasRole("ADMIN")`
- `denyAll()` for every other request
- Order of request matchers
- Custom access denied handler
- Disabling HTTP Basic authentication

### 👤 Logged-in User & Auditing
- Reading the current user from `SecurityContextHolder`
- `ApplicationUtility.getLoggedInUser()`
- Using the logged-in user in `AuditorAware`
- `SYSTEM` fallback for anonymous requests

### 🔃 Sorting
- Static sorting with derived query methods (`OrderBy`)
- Dynamic sorting with `Sort`
- `Sort.by()`
- `ascending()` and `descending()`
- `sortBy` and `sortDir` request parameters
- Default values with `@RequestParam`

### 📄 Pagination
- Why pagination is needed
- `Pageable`
- `PageRequest.of()`
- `Page<T>`
- Zero-based page numbers
- Page metadata (total elements, total pages, page size)
- Combining pagination with sorting
- Converting entities to DTOs with `Page.map()`

### 📬 Contact Message Management
- `ContactResponseDto` record
- Fetching new contact messages
- Closing a contact message with `PATCH`
- Message statuses: `NEW` and `CLOSED`

---

## 🧪 Endpoints Implemented

| Endpoint | Method | Purpose |
|----------|--------|---------|
| `/api/contacts/admin` | `GET` | Returns new contact messages ordered by creation date, using a derived query method |
| `/api/contacts/sort/admin` | `GET` | Returns new contact messages sorted by `sortBy` and `sortDir` |
| `/api/contacts/page/admin` | `GET` | Returns a `Page` of new contact messages using `pageNumber`, `pageSize`, `sortBy`, and `sortDir` |
| `/api/contacts/{id}/status/admin` | `PATCH` | Marks a contact message as `CLOSED` |

Default request parameters: `sortBy=createdAt`, `sortDir=asc`, `pageNumber=0`, `pageSize=10`.

Admin paths are declared in the `adminPaths` bean of `PathsConfig`, and `JobPortalSecurityConfig` applies `hasRole("ADMIN")` to each of them. An authenticated user without the `ADMIN` role receives a `403` JSON response from the custom access denied handler.

---

## 🎯 Learning Outcomes

After completing this section, you will be able to:

- Explain the difference between authentication and authorization.
- Distinguish between roles and authorities in Spring Security.
- Restrict API endpoints to specific roles with `hasRole()`.
- Organize public, secured, and admin paths in one place.
- Return a custom response when access is denied.
- Read the logged-in user from the security context and use it for auditing.
- Sort query results with derived query methods and with `Sort`.
- Paginate query results with `Pageable` and `PageRequest`.
- Return paginated responses with `Page` and map them to DTOs.
- Accept sorting and pagination options as request parameters with default values.

---

## 🛠 Technologies & Components

- Spring Boot
- Spring Security
- Spring Data JPA
- JWT
- `GrantedAuthority`
- `hasRole()`
- `AccessDeniedHandler`
- `SecurityContextHolder`
- `AuditorAware`
- `Sort`
- `Pageable`
- `PageRequest`
- `Page`
- `@RequestParam`
- `@PatchMapping`
- Java records (`ContactResponseDto`)

---

## 📌 Key Takeaways

- Authentication identifies the user, while authorization decides what that user is allowed to do.
- A role is an authority with the `ROLE_` prefix, so `hasRole("ADMIN")` checks for the `ROLE_ADMIN` authority.
- Request matchers are evaluated in order, so specific rules must come before general ones such as `/api/**`.
- Ending the rules with `denyAll()` blocks every path that is not explicitly configured.
- A custom access denied handler gives clients a consistent JSON response for `403` errors.
- The logged-in user is available from `SecurityContextHolder`, which lets JPA auditing record who created or updated a row.
- Derived query methods can sort with `OrderBy`, while a `Sort` parameter lets the client choose the field and direction.
- `Pageable` carries the page number, page size, and sorting in a single argument.
- `Page` returns the requested content together with metadata such as total elements and total pages.
- Page numbers in Spring Data start at zero.
- `Page.map()` converts entities to DTOs without losing the pagination metadata.

---
