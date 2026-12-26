package com.portfolio.portfolio.service;

import com.portfolio.portfolio.dto.ProjectRequestDto;
import com.portfolio.portfolio.dto.ProjectResponseDto;

import java.util.List;

public interface ProjectService {
    ProjectResponseDto add(ProjectRequestDto projectRequestDto);

    ProjectResponseDto update(ProjectRequestDto projectRequestDto);

    ProjectResponseDto delete(String projectName);

    ProjectResponseDto get(String projectName);

    List<ProjectResponseDto> getAll();
}
