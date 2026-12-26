# 👤 Section 19 — Real Feature Development

This section builds real backend workflows for job seekers. It adds profile management with profile picture and resume uploads, job bookmarking (saved jobs), and job application APIs. It also introduces new JPA relationships (`@OneToOne`, `@ManyToMany` with a join table, and `@OneToMany`), with the job seeker endpoints protected by `ROLE_JOB_SEEKER` rules.

---

## 📚 Topics Covered

### 🧑‍💼 User Profile Management
- New `Profile` entity and `profiles` table
- `@OneToOne` relationship between `JobPortalUser` and `Profile`
- Creating or updating a profile in one endpoint (`PUT`)
- Returning profile data without binary fields
- `ProfileDto` validation with `@NotBlank` and `@Size`

### 📎 File Uploads (Profile Picture & Resume)
- `multipart/form-data` requests
- `@RequestPart` for the JSON part and the file parts
- `MultipartFile` and reading file bytes
- Storing files in the database as `MEDIUMBLOB`
- Saving file name and content type with each file
- Converting the JSON part to `ProfileDto` with Jackson `ObjectMapper`
- Returning files as `byte[]` with `HttpHeaders`, `Content-Type`, and `Content-Disposition`

### 🔖 Job Bookmarking (Saved Jobs)
- `@ManyToMany` relationship between `JobPortalUser` and `Job`
- `@JoinTable` with the `saved_jobs` table
- Owning side (`savedJobs`) vs inverse side (`mappedBy = "savedJobs"`)
- Using `Set` with `LinkedHashSet` for collections
- Saving and removing a job without calling `save()` (dirty checking)

### 📝 Job Applications
- New `JobApplication` entity and `job_applications` table
- `@OneToMany` / `@ManyToOne` relationships with `JobPortalUser` and `Job`
- Preventing duplicate applications with `existsByUserIdAndJobId`
- Withdrawing an application with `deleteByUserIdAndJobId`
- Default application status `PENDING`
- Increasing and decreasing `applicationsCount` on the job
- `ApplyJobRequestDto` and `JobApplicationDto`

### 🔐 Job Seeker Authorization
- `ROLE_JOB_SEEKER` protection with `jobseekerPaths`
- Reading the logged-in user email from `Authentication`

---

## 🗄 Database Tables Added

| Table | Purpose | Relationship |
|-------|---------|--------------|
| `profiles` | Job seeker profile, profile picture, and resume | One profile per user |
| `saved_jobs` | Jobs bookmarked by users | Join table between `users` and `jobs` |
| `job_applications` | Job applications submitted by users | Many applications per user and per job |

---

## 🧪 Endpoints Implemented

| Endpoint | Method | Purpose |
|----------|--------|---------|
| `/api/users/profile/jobseeker` | `PUT` | Creates or updates the profile with optional picture and resume |
| `/api/users/profile/jobseeker` | `GET` | Returns the profile of the logged-in user |
| `/api/users/profile/picture/jobseeker` | `GET` | Returns the profile picture |
| `/api/users/profile/resume/jobseeker` | `GET` | Downloads the resume |
| `/api/users/saved-jobs/{jobId}/jobseeker` | `POST` | Saves a job |
| `/api/users/saved-jobs/{jobId}/jobseeker` | `DELETE` | Removes a saved job |
| `/api/users/saved-jobs/jobseeker` | `GET` | Returns the saved jobs |
| `/api/users/job-applications/jobseeker` | `POST` | Applies for a job |
| `/api/users/job-applications/{jobId}/jobseeker` | `DELETE` | Withdraws an application |
| `/api/users/job-applications/jobseeker` | `GET` | Returns the user's job applications |

Job seeker paths are declared in the `jobseekerPaths` bean of `PathsConfig`, and `JobPortalSecurityConfig` applies `hasRole("JOB_SEEKER")` to each of them.

---

## 🎯 Learning Outcomes

After completing this section, you will be able to:

- Build a create-or-update profile API.
- Accept files and JSON together in one `multipart/form-data` request.
- Store and return binary files such as images and resumes.
- Map `@OneToOne`, `@ManyToMany`, and `@OneToMany` relationships correctly.
- Use a join table for a many-to-many relationship.
- Build bookmarking and job application workflows.
- Prevent duplicate records with derived query methods.
- Update entities inside a transaction without calling `save()`.
- Protect endpoints for the job seeker role with a dedicated path list.

---

## 🛠 Technologies & Components

- Spring Boot
- Spring Web MVC (`@RequestPart`, `MultipartFile`, `HttpHeaders`, `MediaType`)
- Spring Data JPA
- Hibernate (`@OneToOne`, `@ManyToMany`, `@JoinTable`, `@OneToMany`, `@ManyToOne`, `@Lob`)
- Jackson (`ObjectMapper`)
- Spring Security (`hasRole("JOB_SEEKER")`, `Authentication`)
- Bean Validation (`@NotNull`, `@NotBlank`, `@Size`, `@Valid`)
- `@Transactional`
- MySQL (`MEDIUMBLOB`, `TEXT`)

---

## 📌 Key Takeaways

- A profile is linked to one user with `@OneToOne`, and the user side uses `mappedBy`.
- `multipart/form-data` lets one request carry a JSON part and file parts.
- Binary data is excluded from normal profile responses and returned only by the file endpoints.
- In `@ManyToMany`, the side with `@JoinTable` is the owning side that writes to the join table.
- `Set` with `LinkedHashSet` avoids duplicates and keeps insertion order.
- Managed entities changed inside `@Transactional` are saved automatically by dirty checking.
- Checking `existsByUserIdAndJobId` before saving prevents duplicate applications.
- Derived delete methods such as `deleteByUserIdAndJobId` need an active transaction.
- Each role gets its own list of protected paths in `PathsConfig`.

---
