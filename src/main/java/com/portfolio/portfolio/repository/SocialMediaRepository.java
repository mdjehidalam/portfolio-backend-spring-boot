package com.portfolio.portfolio.repository;

import com.portfolio.portfolio.entity.SocialMedia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SocialMediaRepository extends JpaRepository<SocialMedia, Long> {

    boolean existsByNameIgnoreCase(String name);
}
