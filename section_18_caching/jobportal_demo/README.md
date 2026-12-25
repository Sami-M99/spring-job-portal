# ⚡ Section 18 — Spring Cache & Performance Optimization

This section introduces caching in Spring and shows how to make APIs faster by avoiding repeated database calls. It covers the Spring Cache abstraction, the `@Cacheable`, `@CachePut`, and `@CacheEvict` annotations, TTL-based caching, and Caffeine integration. The application also gains employer APIs for managing jobs, protected by the new `ROLE_EMPLOYER` rules.

---

## 📚 Topics Covered

### 🧠 Caching Fundamentals
- What is caching?
- Why caching improves performance
- Cache hit vs cache miss
- What data is worth caching
- Stale data and cache consistency

### 🗂 Spring Cache Abstraction
- `spring-boot-starter-cache`
- `@EnableCaching`
- `CacheManager`
- Cache names
- Default in-memory cache vs a cache provider
- How caching works through Spring proxies

### 🏷 Cache Annotations
- `@Cacheable`
- `@CachePut`
- `@CacheEvict`
- `allEntries = true`
- Caching on service methods vs repository methods
- Overriding `save()` and `deleteById()` in a repository to evict a cache

### ⏱ TTL-Based Caching
- Time to live (TTL)
- `expireAfterWrite`
- `maximumSize`
- Choosing different TTLs for different caches

### ☕ Caffeine Integration
- Caffeine as a high-performance local cache
- `CaffeineCache`
- `SimpleCacheManager`
- Java-based configuration with `CaffeineCacheConfig`
- Property-based configuration (`spring.cache.type`, `spring.cache.caffeine.spec`)

### 💼 Employer Job Management
- `ROLE_EMPLOYER` protection with `employerPaths`
- Reading the logged-in employer from `Authentication`
- Listing the employer's company jobs
- Creating a job as `DRAFT`
- Changing a job status to `ACTIVE`, `CLOSED`, or `DRAFT`
- Validating `JobDto` with Bean Validation
- Moving `transformJobToDto` to `ApplicationUtility` for reuse

---

## 🧪 Caches Implemented

| Cache | Used By | Evicted By | TTL | Max Size |
|-------|---------|------------|-----|----------|
| `jobs` | `CompanyRepository.fetchCompaniesWithJobsByStatus` | — | 10 minutes | 5000 |
| `companies` | `CompanyServiceImpl.getAllCompaniesForAdmin` | `CompanyRepository.save`, `deleteById`, `updateCompanyDetails` | 10 minutes | 500 |
| `roles` | `RoleRepository.findRoleByName` | — | 1 day | 100 |

The caches are defined in `CaffeineCacheConfig`. The equivalent property-based configuration is left commented out in `application.properties`.

---

## 🧪 Endpoints Implemented

| Endpoint | Method | Purpose |
|----------|--------|---------|
| `/api/jobs/employer` | `GET` | Returns the jobs of the logged-in employer's company |
| `/api/jobs/employer` | `POST` | Creates a new job as `DRAFT` for the employer's company |
| `/api/jobs/{jobId}/status/employer` | `PATCH` | Changes the status of one of the employer's jobs |

Employer paths are declared in the `employerPaths` bean of `PathsConfig`, and `JobPortalSecurityConfig` applies `hasRole("EMPLOYER")` to each of them.

---

## 🎯 Learning Outcomes

After completing this section, you will be able to:

- Explain how caching reduces database load and response time.
- Enable caching in a Spring Boot application with `@EnableCaching`.
- Cache method results with `@Cacheable`.
- Update and clear caches with `@CachePut` and `@CacheEvict`.
- Keep cached data consistent by evicting caches on write operations.
- Configure TTL and maximum size for each cache.
- Integrate Caffeine with Java configuration or properties.
- Protect endpoints for a new role with a dedicated path list.
- Use the authenticated user inside controller methods through `Authentication`.

---

## 🛠 Technologies & Components

- Spring Boot
- Spring Cache
- Caffeine
- `@EnableCaching`
- `@Cacheable`
- `@CachePut`
- `@CacheEvict`
- `CacheManager`
- `SimpleCacheManager`
- `CaffeineCache`
- Spring Security (`hasRole("EMPLOYER")`, `Authentication`)
- Bean Validation (`@NotBlank`, `@NotNull`, `@DecimalMin`)
- Spring Data JPA

---

## 📌 Key Takeaways

- Caching stores the result of an expensive call so later calls can skip the database.
- `@EnableCaching` is required before any cache annotation takes effect.
- `@Cacheable` returns the cached value when it exists and runs the method only on a cache miss.
- `@CacheEvict` removes stale data after a write, and `allEntries = true` clears the whole cache.
- `@CachePut` always runs the method and stores the new result in the cache.
- Every write that changes cached data must evict or update the related cache.
- TTL and maximum size stop a cache from growing forever or serving data that is too old.
- Caffeine is a fast local cache that plugs into Spring through a `CacheManager`.
- Cache annotations work through proxies, so calls from inside the same class are not cached.
- Rarely changing data, such as roles, is a good candidate for a long TTL.

---
