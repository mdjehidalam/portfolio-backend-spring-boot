package com.portfolio.portfolio.repository;


import com.portfolio.portfolio.entity.Skill;
import com.portfolio.portfolio.entity.SkillCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface SkillRepository extends JpaRepository<Skill, Long> {

    List<Skill> findByCategory(SkillCategory skillCategory);

    @Query("""
                SELECT s FROM Skill s WHERE LOWER(s.name) IN :skillNames
            """)
    List<Skill> getExistingSkills(@Param("skillNames") List<String> skillNames);


}
