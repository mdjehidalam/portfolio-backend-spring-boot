package com.portfolio.portfolio.service;


import com.portfolio.portfolio.dto.SkillRequestDto;
import com.portfolio.portfolio.dto.SkillResponseDto;
import com.portfolio.portfolio.entity.Skill;

import java.util.List;

public interface SkillService {
    SkillResponseDto createSkill(SkillRequestDto skillRequestDto);

    SkillResponseDto updateSkill(SkillRequestDto skillRequestDto);

    SkillResponseDto deleteSkill(SkillRequestDto skillRequestDto);

    List<SkillResponseDto> getSkills();

    SkillResponseDto getSkillByCategoryName(String categoryName);

    List<Skill> getExistingSkills(List<String> skillNames);


}
