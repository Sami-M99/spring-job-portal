package com.sami.jobportal_demo.job.repository;

import com.sami.jobportal_demo.job.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}
