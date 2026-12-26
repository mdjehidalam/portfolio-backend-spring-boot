package com.portfolio.portfolio.repository;

import com.portfolio.portfolio.dto.SkillCategoryResponseDto;
import com.portfolio.portfolio.entity.SkillCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SkillCategoryRepository extends JpaRepository<SkillCategory, Long> {

    boolean existsByName(String name);

    Optional<SkillCategory> findByNameIgnoreCase(String name);

    @Query("""
                SELECT DISTINCT c
                FROM SkillCategory c
                LEFT JOIN FETCH c.skills s
                WHERE LOWER(s.name) IN :skillNames
                ORDER BY c.name
            """)
    List<SkillCategory> findCategoriesWithSkills(
            @Param("skillNames") List<String> skillNames
    );

    boolean existsByNameIgnoreCase(String name);

    Optional<SkillCategoryResponseDto> findByName(String skillCategoryName);
}
