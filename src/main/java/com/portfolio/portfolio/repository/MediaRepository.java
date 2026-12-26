package com.portfolio.portfolio.repository;

import com.portfolio.portfolio.entity.Media;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MediaRepository extends JpaRepository<Media, Long> {
    Optional<Media> findByPublicId(String publicId);

    boolean existsByPublicId(String publicId);

}
