package com.portfolio.portfolio.repository;

import com.portfolio.portfolio.entity.Education;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EducationRepository extends JpaRepository<Education, Long> {
    Optional<Education> findByNameIgnoreCase(String name);
}
