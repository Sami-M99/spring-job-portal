# 🔗 Section 22 — Consuming REST APIs

This section shows how a Spring Boot backend calls other REST APIs. It covers the fluent `RestClient` API and the declarative HTTP Service Client (`@HttpExchange` interfaces), and how to organize several clients into groups with their own base URL, headers, and interceptors. The examples consume the public JSONPlaceholder API (`/todos` and `/posts`) and expose them through the application's own endpoints.

---

## 📚 Topics Covered

### 🌐 RestClient
- `spring-boot-starter-restclient`
- Building a client from `RestClient.Builder`
- `baseUrl` and `defaultHeader`
- `get()`, `post()`, `put()`, and `delete()`
- `uri()` with path variables
- `retrieve()` and `body(...)`
- `ParameterizedTypeReference` for generic lists
- `onStatus(...)` for custom error handling
- `toBodilessEntity()` for responses without a body

### 🧩 HTTP Service Client
- Declarative clients with `@HttpExchange` interfaces
- `@GetExchange`, `@PostExchange`, `@PutExchange`, and `@DeleteExchange`
- `@PathVariable` and `@RequestBody` in client interfaces
- Spring generates the implementation, with no client code to write
- Comparing `RestClientTodoService` (manual) with `TodoService` (declarative)

### 🗂 Service Grouping Strategies
- `@ImportHttpServices` with `group` and `types`
- One group per external API (`todos`, `posts`)
- `RestClientHttpServiceGroupConfigurer`
- Configuring each group with `filterByName(...)` and `forEachClient(...)`
- A different base URL and default headers per group
- Request interceptors for adding headers such as a bearer token

### 🔓 Public Access
- Adding `/api/todos/**` and `/api/posts/**` to `publicPaths`

---

## 🧪 Endpoints Implemented

| Endpoint | Method | Purpose |
|----------|--------|---------|
| `/api/todos` | `GET` | Returns all todos from JSONPlaceholder |
| `/api/todos/{id}` | `GET` | Returns one todo |
| `/api/todos` | `POST` | Creates a todo |
| `/api/todos/{id}` | `PUT` | Updates a todo |
| `/api/todos/{id}` | `DELETE` | Deletes a todo |
| `/api/posts` | `GET` | Returns all posts from JSONPlaceholder |
| `/api/posts/{id}` | `GET` | Returns one post |
| `/api/posts` | `POST` | Creates a post |
| `/api/posts/{id}` | `PUT` | Updates a post |
| `/api/posts/{id}` | `DELETE` | Deletes a post |

`TodoController` uses the `TodoService` HTTP Service Client by default. The equivalent `RestClientTodoService` calls are left commented out so you can switch between them.

---

## 🧭 Client Groups

| Group | Interface | Base URL | Extra Configuration |
|-------|-----------|----------|---------------------|
| `todos` | `TodoService` | `https://jsonplaceholder.typicode.com/todos` | Request interceptor |
| `posts` | `PostService` | `https://jsonplaceholder.typicode.com/posts` | `Accept: application/json` header and request interceptor |

---

## 🎯 Learning Outcomes

After completing this section, you will be able to:

- Call external REST APIs with `RestClient`.
- Handle error responses with `onStatus`.
- Read generic responses with `ParameterizedTypeReference`.
- Define declarative HTTP clients with `@HttpExchange` interfaces.
- Register HTTP Service Clients with `@ImportHttpServices`.
- Group clients and configure each group separately.
- Add default headers and request interceptors to outgoing calls.
- Choose between `RestClient` and HTTP Service Clients.

---

## 🛠 Technologies & Components

- Spring Boot
- `RestClient`
- `RestClient.Builder`
- HTTP Service Client (`@HttpExchange`)
- `@GetExchange`, `@PostExchange`, `@PutExchange`, `@DeleteExchange`
- `@ImportHttpServices`
- `RestClientHttpServiceGroupConfigurer`
- `ParameterizedTypeReference`
- Java records (`TodoDto`, `PostDto`)
- JSONPlaceholder (public test API)

---

## 📌 Key Takeaways

- `RestClient` is the modern, fluent, synchronous HTTP client in Spring.
- HTTP Service Clients turn an annotated interface into a working client.
- Declarative clients remove repeated request-building code.
- Groups keep the configuration of each external API in one place.
- Base URLs, headers, and interceptors can differ per group.
- Interceptors are the right place to add authentication headers to outgoing calls.
- `onStatus` lets you turn HTTP errors into meaningful exceptions.

---
