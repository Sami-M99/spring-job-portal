package com.sami.jobportal_demo.user.repository;

import com.sami.jobportal_demo.user.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
}
