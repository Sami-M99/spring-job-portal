# 🚀 Section 15 — Advanced Queries in Spring Data JPA

This section goes beyond derived query methods and shows how to write custom queries in Spring Data JPA and keep them efficient. It covers JPQL and native SQL queries, named queries declared on the entity, the N+1 query problem, and batch fetching, then applies them to the Job Portal application to load companies together with their active jobs.

---

## 📚 Topics Covered

### 🐢 The N+1 Query Problem
- What is the N+1 problem?
- Lazy loading of `@OneToMany` collections
- One query for the parents plus one query per parent
- Default fetch behavior of `@ManyToOne` vs `@OneToMany`
- Detecting the problem from the generated SQL
- `spring.jpa.show-sql` and `hibernate.format_sql`

### 📝 JPQL Queries
- `@Query` annotation
- Querying entities and fields instead of tables and columns
- `JOIN FETCH`
- `DISTINCT`
- Filtering on a joined collection
- Named parameters with `@Param`

### 🗄 Native SQL Queries
- `@Query` with `nativeQuery = true`
- Querying tables and columns directly
- Positional parameters (`?`)
- JPQL vs native SQL
- Why a native query does not filter the lazily loaded collection
- `@SQLRestriction` as a collection-level filter

### 🏷 Named Queries
- `@NamedQuery` and `@NamedQueries`
- `@NamedNativeQuery` and `@NamedNativeQueries`
- Declaring queries on the entity
- `Entity.methodName` naming convention
- `resultClass` for native named queries
- Linking a repository method to a named query

### 📦 Batch Fetching
- `@BatchSize` on a collection
- `hibernate.default_batch_fetch_size`
- Loading collections for several parents with one `IN` query
- Association-level vs global configuration
- `JOIN FETCH` vs batch fetching

### ⚙️ Applying Queries in the Service Layer
- Replacing `findAll()` with a custom query
- Passing the status through `ApplicationConstants.ACTIVE_STATUS`
- Switching between query approaches to compare the generated SQL

---

## 🧪 Queries Implemented

| Repository Method | Type | Declared In | Notes |
|-------------------|------|-------------|-------|
| `findAllWithJobsByStatus` | JPQL (`@Query`) | `CompanyRepository` | `JOIN FETCH` loads companies and their jobs in one query, using the named parameter `:status` |
| `fetchCompaniesWithJobsByStatus` | Named JPQL query (`@NamedQuery`) | `Company` | Same JPQL declared on the entity; the one currently used by `CompanyServiceImpl` |
| `findAllWithJobsByStatusNative` | Native SQL (`@Query`, `nativeQuery = true`) | `CompanyRepository` | SQL on the `companies` and `jobs` tables, using a positional parameter |
| `fetchCompaniesWithJobsByStatusNative` | Named native query (`@NamedNativeQuery`) | `Company` | Same SQL declared on the entity with `resultClass = Company.class` |

Batch fetching is configured in two places: `@BatchSize(size = 10)` on `Company.jobs`, and `spring.jpa.properties.hibernate.default_batch_fetch_size` (default `50`) in `application.properties`.

`CompanyServiceImpl.getAllCompanies()` calls one of these methods with `ApplicationConstants.ACTIVE_STATUS`. The other calls are left commented out so the approaches can be swapped and compared.

---

## 🎯 Learning Outcomes

After completing this section, you will be able to:

- Explain what the N+1 query problem is and how to spot it in the SQL logs.
- Write custom JPQL queries with `@Query`.
- Load an entity and its collection in a single query using `JOIN FETCH`.
- Write native SQL queries and know when they are a better fit than JPQL.
- Pass values to queries with named and positional parameters.
- Declare named JPQL and native queries on an entity.
- Connect repository methods to named queries through the naming convention.
- Reduce the number of queries with `@BatchSize` and `default_batch_fetch_size`.
- Choose between `JOIN FETCH` and batch fetching for a given use case.

---

## 🛠 Technologies & Components

- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- JPQL
- Native SQL
- `@Query`
- `@Param`
- `@NamedQuery` / `@NamedQueries`
- `@NamedNativeQuery` / `@NamedNativeQueries`
- `@BatchSize`
- `hibernate.default_batch_fetch_size`
- `spring.jpa.show-sql`
- `hibernate.format_sql`

---

## 📌 Key Takeaways

- The N+1 problem appears when one query loads the parent entities and another query runs for each parent's lazy collection.
- Logging the generated SQL is the simplest way to count how many queries a request really runs.
- JPQL works with entities and their fields, while native queries work with database tables and columns.
- `JOIN FETCH` loads an entity and its association in a single query.
- `DISTINCT` keeps each company once in the result, even when it has several matching jobs.
- With `JOIN FETCH`, the condition on the job status also limits which jobs are loaded for each company.
- A native query that returns only company columns leaves the jobs to be loaded afterwards, without the status filter.
- Named queries keep the query text on the entity and are matched to repository methods by the `Entity.methodName` convention.
- Batch fetching does not remove the extra queries, but it loads the collections of several parents in one `IN` query.
- `@BatchSize` tunes a single association, while `default_batch_fetch_size` sets a default for the whole application.

---
