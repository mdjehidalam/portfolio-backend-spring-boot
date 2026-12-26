package com.portfolio.portfolio.ServiceImplementation;

import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.dto.SkillCategoryRequestDto;
import com.portfolio.portfolio.dto.SkillCategoryResponseDto;
import com.portfolio.portfolio.entity.SkillCategory;
import com.portfolio.portfolio.exception.customException.CustomException;
import com.portfolio.portfolio.repository.SkillCategoryRepository;
import com.portfolio.portfolio.service.SkillCategoryService;
import com.portfolio.portfolio.utils.ProjectResponseHelpDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SkillCategoryServiceImp implements SkillCategoryService {
    private final SkillCategoryRepository skillCategoryRepository;


    public SkillCategoryServiceImp(SkillCategoryRepository skillCategoryRepository) {
        this.skillCategoryRepository = skillCategoryRepository;
    }

    private SkillCategoryResponseDto skillCategoryToSkillCategoryResponseDto(SkillCategory skillCategory) {
        if (skillCategory == null) {
            return new SkillCategoryResponseDto();
        }
        return SkillCategoryResponseDto
                .builder()
                .name(skillCategory.getName())
                .description(skillCategory.getDescription())
                .displayOrder(skillCategory.getDisplayOrder())
                .isShow(skillCategory.getIsShow())
                .build();
    }

    private SkillCategory skillRequestDtoToSkillCategory(SkillCategoryRequestDto skillCategoryRequestDto) {
        if (skillCategoryRequestDto == null
                || skillCategoryRequestDto.getName() == null
                || skillCategoryRequestDto.getName().isBlank()
                || skillCategoryRequestDto.getDescription() == null
                || skillCategoryRequestDto.getDescription().isBlank()
                || skillCategoryRequestDto.getDisplayOrder() == null
                || skillCategoryRequestDto.getIsShow() == null
        ) throw new CustomException("Incomplete Detailed of Category", Code.BAD_REQUEST);
        return SkillCategory
                .builder()
                .name(skillCategoryRequestDto.getName().trim())
                .description(skillCategoryRequestDto.getDescription().trim())
                .displayOrder(skillCategoryRequestDto.getDisplayOrder())
                .isShow(skillCategoryRequestDto.getIsShow())
                .build();
    }

    @Override
    public List<SkillCategoryResponseDto> findAll() {
        List<SkillCategory> skillCategories = skillCategoryRepository.findAll();
        List<SkillCategoryResponseDto> skillCategoryResponseDtos = new ArrayList<>();
        for (SkillCategory skillCategory : skillCategories) {
            skillCategoryResponseDtos.add(skillCategoryToSkillCategoryResponseDto(skillCategory));
        }
        return skillCategoryResponseDtos;
    }

    @Override
    public SkillCategoryResponseDto save(SkillCategoryRequestDto skillCategoryRequestDto) {

        SkillCategory skillCategory = skillRequestDtoToSkillCategory(skillCategoryRequestDto);

        if (skillCategoryRepository.existsByNameIgnoreCase(skillCategory.getName()))
            throw new CustomException(
                    "Skill Category Already Exists",
                    Code.SKILL_CATEGORY_ALREADY_EXISTS
            );

        return skillCategoryToSkillCategoryResponseDto(
                skillCategoryRepository
                        .save(skillCategory));
    }

    @Override
    public SkillCategoryResponseDto update(SkillCategoryRequestDto skillCategoryRequestDto) {
        SkillCategory skillCategory = skillRequestDtoToSkillCategory(skillCategoryRequestDto);

        SkillCategory savedSkillCategory = skillCategoryRepository
                .findByNameIgnoreCase(skillCategory.getName())
                .orElseThrow(() -> new CustomException("Skill Category Not Found", Code.NOT_FOUND));

        skillCategory.setId(savedSkillCategory.getId());
        return skillCategoryToSkillCategoryResponseDto(skillCategoryRepository.save(skillCategory));
    }

    @Override
    public SkillCategoryResponseDto deleteByName(String skillCategoryName) {
        if (skillCategoryName == null || skillCategoryName.isEmpty() || skillCategoryName.isBlank()) {
            throw new CustomException("Invalid skill category name", Code.SKILL_CATEGORY_NOT_FOUND);
        }

        SkillCategory category = skillCategoryRepository.findByNameIgnoreCase(skillCategoryName.trim())
                .orElseThrow(() -> new CustomException("Invalid skill category name", Code.SKILL_CATEGORY_NOT_FOUND));
        skillCategoryRepository.delete(category);
        return skillCategoryToSkillCategoryResponseDto(category);
    }

    public List<ProjectResponseHelpDto> findCategoriesWithSkills(List<String> skillNames) {
        skillNames = skillNames.stream()
                .map(s -> s.trim())
                .map(s -> s.toLowerCase())
                .toList();
        List<ProjectResponseHelpDto> projectResponseHelpDtos = new ArrayList<>();
        List<SkillCategory> skillCategories = skillCategoryRepository.findCategoriesWithSkills(skillNames);
        for (SkillCategory skillCategory : skillCategories) {
            projectResponseHelpDtos.add(
                    ProjectResponseHelpDto.builder()
                            .categoryName(skillCategory.getName())
                            .skills(
                                    skillCategory.getSkills().stream()
                                            .map(s -> s.getName())
                                            .toList()
                            )
                            .build()
            );
        }

        return projectResponseHelpDtos;
    }

}
