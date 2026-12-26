package com.portfolio.portfolio.ServiceImplementation;

import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.dto.SkillRequestDto;
import com.portfolio.portfolio.dto.SkillResponseDto;
import com.portfolio.portfolio.entity.Skill;
import com.portfolio.portfolio.entity.SkillCategory;
import com.portfolio.portfolio.exception.customException.CustomException;
import com.portfolio.portfolio.repository.SkillCategoryRepository;
import com.portfolio.portfolio.repository.SkillRepository;
import com.portfolio.portfolio.service.SkillService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SkillServiceImp implements SkillService {

    private final SkillRepository skillRepository;
    private final SkillCategoryRepository skillCategoryRepository;

    public SkillServiceImp(
            SkillRepository skillRepository,
            SkillCategoryRepository skillCategoryRepository
    ) {
        this.skillRepository = skillRepository;
        this.skillCategoryRepository = skillCategoryRepository;
    }

    // =====================================================
    // 1. FIND SKILL CATEGORY
    // =====================================================

    private SkillCategory findSkillCategory(String categoryName) {

        if (categoryName == null || categoryName.isBlank()) {
            throw new CustomException(
                    "Skill category name is empty",
                    Code.BAD_REQUEST
            );
        }

        return skillCategoryRepository
                .findByNameIgnoreCase(categoryName.trim())
                .orElseThrow(() -> new CustomException(
                        "Skill category not found",
                        Code.SKILL_CATEGORY_NOT_FOUND
                ));
    }

    // =====================================================
    // 2. VALIDATE SKILL REQUEST
    // =====================================================

    private void validateSkillRequest(SkillRequestDto dto) {

        if (dto == null) {
            throw new CustomException(
                    "Skill request is empty",
                    Code.BAD_REQUEST
            );
        }

        if (dto.getSkills() == null || dto.getSkills().isEmpty()
                || dto.getProficiency() == null
                || dto.getIcons() == null
                || dto.getIsShow() == null
                || dto.getDisplayOrder() == null) {

            throw new CustomException(
                    "Skill details are incomplete",
                    Code.BAD_REQUEST
            );
        }

        int size = dto.getSkills().size();

        // All parallel lists must have equal sizes
        if (dto.getProficiency().size() != size
                || dto.getIcons().size() != size
                || dto.getIsShow().size() != size
                || dto.getDisplayOrder().size() != size) {

            throw new CustomException(
                    "All skill lists must have equal sizes",
                    Code.BAD_REQUEST
            );
        }

        for (int i = 0; i < size; i++) {

            String name = dto.getSkills().get(i);
            Integer proficiency = dto.getProficiency().get(i);
            Boolean isShow = dto.getIsShow().get(i);
            Integer displayOrder = dto.getDisplayOrder().get(i);

            if (name == null || name.isBlank()) {
                throw new CustomException(
                        "Skill name cannot be empty",
                        Code.BAD_REQUEST
                );
            }

            if (proficiency == null
                    || proficiency < 0
                    || proficiency > 100) {

                throw new CustomException(
                        "Proficiency must be between 0 and 100",
                        Code.BAD_REQUEST
                );
            }

            if (isShow == null) {
                throw new CustomException(
                        "Skill visibility cannot be empty",
                        Code.BAD_REQUEST
                );
            }

            if (displayOrder == null || displayOrder < 0) {
                throw new CustomException(
                        "Display order cannot be negative",
                        Code.BAD_REQUEST
                );
            }
        }

        // Prevent duplicate skill names in the same request
        long uniqueCount = dto.getSkills().stream()
                .map(String::trim)
                .map(String::toLowerCase)
                .distinct()
                .count();

        if (uniqueCount != size) {
            throw new CustomException(
                    "Duplicate skill names are not allowed",
                    Code.BAD_REQUEST
            );
        }
    }

    // =====================================================
    // 3. REQUEST DTO TO SKILL ENTITY
    // =====================================================

    private List<Skill> skillRequestDtotoSkill(
            SkillRequestDto dto,
            SkillCategory category
    ) {

        validateSkillRequest(dto);

        List<Skill> skills = new ArrayList<>();

        for (int i = 0; i < dto.getSkills().size(); i++) {

            Skill skill = Skill.builder()
                    .name(dto.getSkills().get(i).trim())
                    .category(category)
                    .proficiency(dto.getProficiency().get(i))
                    .icon(dto.getIcons().get(i))
                    .isShow(dto.getIsShow().get(i))
                    .displayOrder(dto.getDisplayOrder().get(i))
                    .build();

            skills.add(skill);
        }

        return skills;
    }

    // =====================================================
    // 4. SKILL ENTITY TO RESPONSE DTO
    // =====================================================

    private SkillResponseDto skilltoSkillResponseDto(
            List<Skill> skills
    ) {

        SkillResponseDto dto = new SkillResponseDto();
        dto.setId(skills.get(0).getId());
        dto.setSkills(new ArrayList<>());
        dto.setProficiency(new ArrayList<>());
        dto.setIcons(new ArrayList<>());
        dto.setIsShow(new ArrayList<>());
        dto.setDisplayOrder(new ArrayList<>());

        if (skills == null || skills.isEmpty()) {
            return dto;
        }

        // Sort skills by display order
        List<Skill> sortedSkills = skills.stream()
                .sorted(Comparator.comparing(
                        Skill::getDisplayOrder,
                        Comparator.nullsLast(Comparator.naturalOrder())
                ))
                .toList();

        dto.setCategory(
                sortedSkills.get(0).getCategory().getName()
        );

        for (Skill skill : sortedSkills) {

            dto.getSkills().add(skill.getName());
            dto.getProficiency().add(skill.getProficiency());
            dto.getIcons().add(skill.getIcon());
            dto.getIsShow().add(skill.getIsShow());
            dto.getDisplayOrder().add(skill.getDisplayOrder());
        }

        return dto;
    }

    // =====================================================
    // 5. CREATE SKILLS
    // =====================================================

    @Transactional
    @Override
    public SkillResponseDto createSkill(SkillRequestDto dto) {

        validateSkillRequest(dto);

        SkillCategory category =
                findSkillCategory(dto.getCategory());

        List<Skill> requestedSkills =
                skillRequestDtotoSkill(dto, category);

        // Fetch existing skills in this category
        List<Skill> existingSkills =
                skillRepository.findByCategory(category);

        // Filter out duplicate skills
        List<Skill> newSkills = requestedSkills.stream()
                .filter(requested -> existingSkills.stream()
                        .noneMatch(existing ->
                                existing.getName().equalsIgnoreCase(
                                        requested.getName()
                                )
                        )
                )
                .toList();

// No new skills available
        if (newSkills.isEmpty()) {
            throw new CustomException(
                    "All requested skills already exist",
                    Code.BAD_REQUEST
            );
        }


        List<Skill> savedSkills =
                skillRepository.saveAll(newSkills);

        return skilltoSkillResponseDto(savedSkills);
    }

    // =====================================================
    // 6. UPDATE SKILLS
    // =====================================================

    @Transactional
    @Override
    public SkillResponseDto updateSkill(SkillRequestDto dto) {

        validateSkillRequest(dto);

        SkillCategory category =
                findSkillCategory(dto.getCategory());

        // Fetch existing skills of this category
        List<Skill> existingSkills =
                skillRepository.findByCategory(category);

        List<Skill> updatedSkills = new ArrayList<>();

        for (int i = 0; i < dto.getSkills().size(); i++) {

            String requestedName =
                    dto.getSkills().get(i).trim();

            // Find existing skill by name in this category
            Skill existingSkill = existingSkills.stream()
                    .filter(skill ->
                            skill.getName().equalsIgnoreCase(requestedName))
                    .findFirst()
                    .orElseThrow(() -> new CustomException(
                            "Skill not found: " + requestedName,
                            Code.SKILL_NOT_FOUND
                    ));

            // Update existing entity, not create a new entity
            existingSkill.setProficiency(
                    dto.getProficiency().get(i)
            );

            existingSkill.setIcon(
                    dto.getIcons().get(i)
            );

            existingSkill.setIsShow(
                    dto.getIsShow().get(i)
            );

            existingSkill.setDisplayOrder(
                    dto.getDisplayOrder().get(i)
            );

            updatedSkills.add(existingSkill);
        }

        List<Skill> savedSkills =
                skillRepository.saveAll(updatedSkills);

        return skilltoSkillResponseDto(savedSkills);
    }

    // =====================================================
    // 7. DELETE SKILLS
    // =====================================================

    @Transactional
    @Override
    public SkillResponseDto deleteSkill(SkillRequestDto dto) {

        if (dto == null) {
            throw new CustomException(
                    "Skill request is empty",
                    Code.BAD_REQUEST
            );
        }

        SkillCategory category =
                findSkillCategory(dto.getCategory());

        List<String> requestedSkills = dto.getSkills();

        if (requestedSkills == null || requestedSkills.isEmpty()) {
            throw new CustomException(
                    "No skills provided for deletion",
                    Code.BAD_REQUEST
            );
        }

        // Validate skill names
        if (requestedSkills.stream()
                .anyMatch(name -> name == null || name.isBlank())) {

            throw new CustomException(
                    "Skill names cannot be empty",
                    Code.BAD_REQUEST
            );
        }

        // Normalize requested names
        List<String> normalizedNames = requestedSkills.stream()
                .map(String::trim)
                .toList();

        // Check duplicate names
        long uniqueCount = normalizedNames.stream()
                .map(String::toLowerCase)
                .distinct()
                .count();

        if (uniqueCount != normalizedNames.size()) {
            throw new CustomException(
                    "Duplicate skill names in deletion request",
                    Code.BAD_REQUEST
            );
        }

        // Fetch existing skills from category
        List<Skill> existingSkills =
                skillRepository.findByCategory(category);

        // Find skills that do not exist
        List<String> missingSkills = normalizedNames.stream()
                .filter(name -> existingSkills.stream()
                        .noneMatch(existing ->
                                existing.getName().equalsIgnoreCase(name)))
                .toList();

        // Do not delete anything if one skill is missing
        if (!missingSkills.isEmpty()) {
            throw new CustomException(
                    "Skills not found: "
                            + String.join(", ", missingSkills),
                    Code.SKILL_NOT_FOUND
            );
        }

        // Get actual database entities
        List<Skill> skillsToDelete = existingSkills.stream()
                .filter(existing -> normalizedNames.stream()
                        .anyMatch(name ->
                                existing.getName().equalsIgnoreCase(name)))
                .toList();

        // Prepare response before deletion
        SkillResponseDto response =
                skilltoSkillResponseDto(skillsToDelete);

        skillRepository.deleteAll(skillsToDelete);

        return response;
    }

    // =====================================================
    // 8. GET ALL SKILLS GROUPED BY CATEGORY
    // =====================================================

    @Transactional(readOnly = true)
    @Override
    public List<SkillResponseDto> getSkills() {

        List<Skill> skills = skillRepository.findAll();

        return skills.stream()
                .collect(Collectors.groupingBy(
                        Skill::getCategory,
                        LinkedHashMap::new,
                        Collectors.toList()
                ))
                .values()
                .stream()
                .map(this::skilltoSkillResponseDto)
                .toList();
    }

    // =====================================================
    // 9. GET SKILLS BY CATEGORY NAME
    // =====================================================

    @Transactional(readOnly = true)
    @Override
    public SkillResponseDto getSkillByCategoryName(
            String categoryName
    ) {

        SkillCategory category =
                findSkillCategory(categoryName);

        List<Skill> skills =
                skillRepository.findByCategory(category);

        return skilltoSkillResponseDto(skills);
    }

    @Override
    public List<Skill> getExistingSkills(List<String> skillNames) {
        if (skillNames.isEmpty() || skillNames == null)
            throw new CustomException("invalid skill names", Code.SKILL_NOT_FOUND);
        List<String> finalNames = skillNames.stream()
                .filter(name -> !name.isBlank())
                .map(String::trim)
                .map(String::toLowerCase)
                .distinct()
                .collect(Collectors.toList());
        List<Skill> skills = skillRepository.getExistingSkills(finalNames).stream().distinct().collect(Collectors.toList());
        if (skills.isEmpty()) throw new CustomException("skill not found", Code.SKILL_NOT_FOUND);
        return skills;
    }


}
