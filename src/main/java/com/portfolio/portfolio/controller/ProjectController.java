package com.portfolio.portfolio.controller;

import com.portfolio.portfolio.advices.ApiResponse;
import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.dto.ProjectRequestDto;
import com.portfolio.portfolio.dto.ProjectResponseDto;
import com.portfolio.portfolio.service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProjectController {
    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping("/projects")
    public ResponseEntity<ApiResponse<ProjectResponseDto>> save(@ModelAttribute ProjectRequestDto requestDto) {
        Code code = Code.PROJECT_CREATED;
        return ResponseEntity.status(code.getStatus())
                .body(
                        ApiResponse.<ProjectResponseDto>builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(projectService.add(requestDto))
                                .build()
                );
    }

    @PutMapping("/projects")
    public ResponseEntity<ApiResponse<ProjectResponseDto>> update(@ModelAttribute ProjectRequestDto requestDto) {
        Code code = Code.PROJECT_UPDATED;
        return ResponseEntity.status(code.getStatus())
                .body(
                        ApiResponse.<ProjectResponseDto>builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(projectService.update(requestDto))
                                .build()
                );
    }

    @GetMapping("/projects/{project-name}")
    public ResponseEntity<ApiResponse<ProjectResponseDto>> get(@PathVariable("project-name") String projectName) {
        Code code = Code.PROJECT_FETCHED;
        return ResponseEntity.status(code.getStatus())
                .body(
                        ApiResponse.<ProjectResponseDto>builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(projectService.get(projectName))
                                .build()
                );
    }

    @GetMapping("/projects")
    public ResponseEntity<ApiResponse<List<ProjectResponseDto>>> getAll() {
        Code code = Code.PROJECT_FETCHED;
        return ResponseEntity.status(code.getStatus())
                .body(
                        ApiResponse.<List<ProjectResponseDto>>builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(projectService.getAll())
                                .build()
                );
    }


}
