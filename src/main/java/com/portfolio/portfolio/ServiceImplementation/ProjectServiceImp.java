package com.portfolio.portfolio.ServiceImplementation;

import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.dto.ProjectRequestDto;
import com.portfolio.portfolio.dto.ProjectResponseDto;
import com.portfolio.portfolio.entity.Media;
import com.portfolio.portfolio.entity.Project;
import com.portfolio.portfolio.entity.Skill;
import com.portfolio.portfolio.exception.customException.CustomException;
import com.portfolio.portfolio.repository.ProjectRepository;
import com.portfolio.portfolio.service.MediaService;
import com.portfolio.portfolio.service.ProjectService;
import com.portfolio.portfolio.service.SkillCategoryService;
import com.portfolio.portfolio.service.SkillService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectServiceImp implements ProjectService {

    private final ProjectRepository projectRepository;
    private final MediaService mediaService;
    private final SkillService skillService;
    private final SkillCategoryService skillCategoryService;

    public ProjectServiceImp(ProjectRepository projectRepository,
                             MediaService mediaService,
                             SkillService skillService,
                             SkillCategoryService skillCategoryService
    ) {
        this.projectRepository = projectRepository;
        this.mediaService = mediaService;
        this.skillService = skillService;
        this.skillCategoryService = skillCategoryService;
    }


    private Project mapProjectRequestDtoToProject(
            ProjectRequestDto request
    ) {

        // 1. Validate project name
        if (request.getName() == null || request.getName().isBlank()) {
            throw new CustomException(
                    "Project name is required",
                    Code.PROJECT_INVALID_DETAILS
            );
        }

        String projectName = request.getName().trim();


        // 4. Fetch and validate existing skills
        List<Skill> skills = skillService
                .getExistingSkills(request.getSkills().stream().toList());

        // 5. Upload project images
        List<Media> images = mediaService
                .uploadMultiple(request.getImages().stream().toList());

        // 6. Build Project entity
        return Project.builder()
                .name(projectName)
                .description(
                        request.getDescription() != null
                                ? request.getDescription().trim()
                                : null
                )
                .videoUrl(request.getVideoUrl())
                .githubUrl(
                        request.getGithubUrl() != null
                                ? request.getGithubUrl().trim()
                                : null
                )
                .liveUrl(
                        request.getLiveUrl() != null
                                ? request.getLiveUrl().trim()
                                : null
                )
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .displayOrder(
                        request.getDisplayOrder() != null
                                ? request.getDisplayOrder()
                                : 0
                )
                .isShow(
                        request.getIsShow() == null || request.getIsShow()
                )
                .skills(
                        skills != null
                                ? new HashSet<>(skills)
                                : new HashSet<>()
                )
                .images(
                        images != null
                                ? new HashSet<>(images)
                                : new HashSet<>()
                )
                .build();
    }

    private ProjectResponseDto mapProjectToProjectResponse(Project project) {
        if (project.getSkills() == null || project.getSkills().isEmpty()) {
            throw new CustomException("Project Not found", Code.PROJECT_NOT_FOUND);
        }


        return ProjectResponseDto.builder()
                .id(project.getId())
                .name(project.getName())
                .description(project.getDescription())
                .videoUrl(project.getVideoUrl())
                .githubUrl(project.getGithubUrl())
                .liveUrl(project.getLiveUrl())
                .displayOrder(project.getDisplayOrder())
                .isShow(project.getIsShow())
                .skills(
                        skillCategoryService.findCategoriesWithSkills(
                                project
                                        .getSkills()
                                        .stream()
                                        .map(s -> s.getName())
                                        .collect(Collectors.toList())
                        )
                )
                .images(project.getImages().stream().map(s -> s.getSecureUrl()).collect(Collectors.toSet()))
                .startDate(project.getStartDate())
                .endDate(project.getEndDate())
                .build();

    }

    @Transactional
    @Override
    public ProjectResponseDto add(ProjectRequestDto projectRequestDto) {
        // 2. Check duplicate project name
        String projectName = projectRequestDto.getName().trim();
        if (projectName.isBlank() || projectName == null) {
            throw new CustomException("Project name is required", Code.PROJECT_INVALID_DETAILS);
        }
        if (projectRepository.existsByNameIgnoreCase(projectName)) {
            throw new CustomException(
                    "Project already exists",
                    Code.PROJECT_ALREADY_EXISTS
            );
        }
        Project project = projectRepository
                .save(mapProjectRequestDtoToProject(projectRequestDto));
        return mapProjectToProjectResponse(project);
    }

    @Transactional
    @Override
    public ProjectResponseDto update(ProjectRequestDto projectRequestDto) {
        if (projectRequestDto == null ||
                projectRequestDto.getName() == null ||
                projectRequestDto.getName().isBlank() || projectRequestDto.getId() == null
        ) {
            throw new CustomException(
                    "Id is Required",
                    Code.PROJECT_INVALID_DETAILS
            );
        }

        Project project = projectRepository.findById(projectRequestDto.getId())
                .orElseThrow(() ->
                        new CustomException(
                                "Project not found",
                                Code.PROJECT_NOT_FOUND)
                );

        if (!project.getName().equals(projectRequestDto.getName())) {
            if (projectRepository.existsByNameIgnoreCase(projectRequestDto.getName().trim())) {
                throw new CustomException("Project already exists", Code.PROJECT_ALREADY_EXISTS);
            }
        }
        if (projectRequestDto.getImages() == null && projectRequestDto.getImages().isEmpty()) {
            mediaService
                    .deleteAllByPublicIds(project.getImages().stream().map(i -> i.getPublicId()).toList());
        }
        Project updatedProject = mapProjectRequestDtoToProject(projectRequestDto);
        updatedProject.setId(project.getId());
        return mapProjectToProjectResponse(projectRepository.save(updatedProject));
    }

    @Transactional
    @Override
    public ProjectResponseDto delete(String projectName) {
        if (projectName == null || projectName.isEmpty()) {
            throw new CustomException("Project name is required", Code.PROJECT_INVALID_DETAILS);
        }
        Project p = projectRepository.findByNameIgnoreCase(projectName.trim())
                .orElseThrow(() -> new CustomException(
                        "Project not found",
                        Code.PROJECT_NOT_FOUND)
                );

        projectRepository.delete(p);

        return mapProjectToProjectResponse(p);
    }


    @Transactional(readOnly = true)
    @Override
    public ProjectResponseDto get(String projectName) {
        if (projectName == null || projectName.isEmpty()) {
            throw new CustomException("Project name is required", Code.PROJECT_INVALID_DETAILS);
        }
        Project p = projectRepository.findByNameIgnoreCase(projectName.trim())
                .orElseThrow(() -> new CustomException(
                        "Project not found",
                        Code.PROJECT_NOT_FOUND)
                );
        return mapProjectToProjectResponse(p);
    }


    @Override
    public List<ProjectResponseDto> getAll() {

        List<Project> projects = projectRepository.findAll();
        List<ProjectResponseDto> projectResponseDtos = new ArrayList<>();
        for (Project p : projects) {
            projectResponseDtos.add(mapProjectToProjectResponse(p));
        }
        return projectResponseDtos;
    }
}
