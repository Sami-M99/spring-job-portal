# 🔐 Section 12 — CSRF Protection & Secure Session Authentication

This section focuses on protecting Spring Boot applications against **Cross-Site Request Forgery (CSRF)** attacks. It explains how CSRF exploits session-based authentication, why browsers automatically send cookies, and how Spring Security prevents these attacks using CSRF Tokens.

You'll also learn how to configure CSRF protection, expose tokens to frontend applications such as React, and understand the internal components that participate in the CSRF validation process.

---

## 📚 Topics Covered

### 🛡️ Understanding CSRF
- What is Cross-Site Request Forgery (CSRF)
- How CSRF attacks work
- Why Session Authentication is vulnerable
- Browser behavior with Cookies
- Same-Origin Policy
- Real-world CSRF attack scenario
- Safe vs Non-Safe HTTP Methods

### 🔐 CSRF Tokens
- What is a CSRF Token
- Token generation
- Cookie vs Header validation
- XSRF-TOKEN Cookie
- X-XSRF-TOKEN Header
- Why both Cookie and Header are required
- CSRF Token validation process

### ⚙️ Spring Security CSRF Configuration
- Enabling CSRF protection
- `CookieCsrfTokenRepository`
- `HttpSessionCsrfTokenRepository`
- `CsrfTokenRepository`
- `CsrfTokenRequestAttributeHandler`
- `withHttpOnlyFalse()`
- `CsrfFilter`
- Ignoring specific request matchers

### 🌐 Frontend Integration
- Creating a CSRF Token REST endpoint
- Returning the CSRF Token to the frontend
- Reading CSRF Cookies in React
- Sending CSRF Tokens in request headers
- End-to-End request flow
- React and Spring Security integration

### 🧩 Spring Security Components
- CsrfFilter
- CsrfTokenRepository
- CookieCsrfTokenRepository
- HttpSessionCsrfTokenRepository
- DefaultCsrfToken
- CsrfTokenRequestAttributeHandler
- Custom CsrfController

---

## 🎯 Learning Outcomes

After completing this section, you will be able to:

- Understand how CSRF attacks are performed.
- Explain why Session-based authentication requires CSRF protection.
- Configure CSRF protection correctly in Spring Security.
- Generate and validate CSRF Tokens.
- Integrate Spring Security CSRF protection with React applications.
- Know when CSRF protection should be enabled or disabled.
- Build secure session-based authentication systems following Spring Security best practices.

---

## 🛠 Technologies & Components

- Spring Security
- Spring Boot
- CSRF Protection
- Session Authentication
- HTTP Cookies
- CookieCsrfTokenRepository
- HttpSessionCsrfTokenRepository
- CsrfFilter
- CsrfTokenRepository
- CsrfTokenRequestAttributeHandler
- React
- REST APIs

---

## 📌 Key Takeaways

- CSRF attacks exploit **authenticated browser sessions**, not stolen passwords.
- Browsers automatically send Cookies, making Session-based authentication vulnerable.
- Spring Security protects applications using **CSRF Tokens**.
- A valid request must include both the CSRF Cookie and the corresponding Header.
- `CookieCsrfTokenRepository` is the preferred solution for SPA frameworks such as React and Angular.
- CSRF protection is essential for applications that rely on **Sessions and Cookies**.
- Stateless APIs that authenticate using JWT in the `Authorization` header generally do not require CSRF protection.

---
