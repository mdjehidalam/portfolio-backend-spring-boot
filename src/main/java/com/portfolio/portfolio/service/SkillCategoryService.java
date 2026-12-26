package com.portfolio.portfolio.service;

import com.portfolio.portfolio.dto.SkillCategoryRequestDto;
import com.portfolio.portfolio.dto.SkillCategoryResponseDto;
import com.portfolio.portfolio.utils.ProjectResponseHelpDto;

import java.util.List;

public interface SkillCategoryService {
    List<SkillCategoryResponseDto> findAll();

    SkillCategoryResponseDto save(SkillCategoryRequestDto skillCategoryRequestDto);

    SkillCategoryResponseDto update(SkillCategoryRequestDto skillCategoryRequestDto);

    SkillCategoryResponseDto deleteByName(String skillCategoryName);

    List<ProjectResponseHelpDto> findCategoriesWithSkills(List<String> skillNames);
}
