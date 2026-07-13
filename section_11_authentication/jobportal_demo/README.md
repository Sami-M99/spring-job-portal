# 🔐 Section 11 — Authentication: From Passwords to JWT

This section focuses on the core concepts and practical implementation of authentication in Spring Security. It begins with securing user passwords using modern hashing techniques, then moves to managing users with `InMemoryUserDetailsManager`, and finally introduces JWT-based authentication by generating, validating, and processing JSON Web Tokens through custom security filters.

---

## 📚 Topics Covered

### 🔑 Password Security
- Why storing plain-text passwords is dangerous
- Encoding vs Encryption vs Hashing
- One-way hashing concepts
- Brute Force Attack
- Rainbow Table Attack
- Salt and its importance
- Why BCrypt is the recommended hashing algorithm

### 🛡️ PasswordEncoder
- PasswordEncoder interface
- `encode()` vs `matches()`
- Available password encoders
- BCryptPasswordEncoder
- Password hashing best practices

### 👥 User Management
- Creating multiple users in Spring Security
- UserDetails
- UserDetailsService
- UserDetailsManager
- InMemoryUserDetailsManager
- Builder Pattern for creating users
- Authentication Flow using in-memory users

### 🔄 Authentication Flow
- HTTP Basic Authentication
- BasicAuthenticationFilter
- ProviderManager
- DaoAuthenticationProvider
- Password verification process
- Authentication success and failure

### 🎫 JWT (JSON Web Token)
- Introduction to JWT
- JWT structure (Header, Payload, Signature)
- Stateless Authentication
- JWT generation
- JWT validation
- Claims
- Secret Key
- Token expiration

### ⚙️ Custom JWT Filters
- JwtTokenGeneratorFilter
- JwtTokenValidatorFilter
- OncePerRequestFilter
- Authorization Header
- Bearer Token
- SecurityContextHolder
- Authentication creation from JWT
- Filter Chain
- Public endpoints
- `shouldNotFilter()`
- `addFilterBefore()`
- `addFilterAfter()`

---

## 🎯 Learning Outcomes

After completing this section, you will be able to:

- Understand the differences between Encoding, Encryption, and Hashing.
- Secure passwords using `BCryptPasswordEncoder`.
- Create and manage users with `InMemoryUserDetailsManager`.
- Explain the complete Spring Security authentication flow.
- Generate JWT tokens after successful authentication.
- Validate JWT tokens on every incoming request.
- Implement custom authentication filters.
- Store authenticated users inside the `SecurityContext`.
- Build the foundation for stateless REST API authentication.

---

## 🛠 Technologies & Components

- Spring Security
- BCryptPasswordEncoder
- PasswordEncoder
- UserDetails
- UserDetailsService
- InMemoryUserDetailsManager
- DaoAuthenticationProvider
- ProviderManager
- BasicAuthenticationFilter
- OncePerRequestFilter
- JWT (JJWT)
- SecurityContextHolder

---

## 📌 Key Takeaways

- Passwords should **never** be stored in plain text.
- BCrypt automatically generates and manages Salt.
- `PasswordEncoder` handles password hashing and verification.
- `UserDetailsService` is responsible for loading user information.
- `InMemoryUserDetailsManager` is ideal for learning and testing but not for production.
- JWT enables **stateless authentication** by removing the need for server-side sessions.
- Every incoming JWT must be validated before accessing protected resources.
- Custom security filters allow full control over the authentication process.

---
