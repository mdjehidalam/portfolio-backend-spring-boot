package com.portfolio.portfolio.controller;


import com.portfolio.portfolio.advices.ApiResponse;
import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.dto.SkillRequestDto;
import com.portfolio.portfolio.dto.SkillResponseDto;
import com.portfolio.portfolio.service.SkillService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SkillController {
    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    @PostMapping("/skills")
    public ResponseEntity<ApiResponse<SkillResponseDto>> getSkills(@RequestBody SkillRequestDto skillRequestDto) {

        Code code = Code.SKILL_CREATED;
        return ResponseEntity.status(code.getStatus()).body(
                ApiResponse.<SkillResponseDto>builder()
                        .code(code.toString())
                        .message(code.getMessage())
                        .data(skillService.createSkill(skillRequestDto))
                        .build()

        );
    }

    @PutMapping("/skills")
    public ResponseEntity<ApiResponse<SkillResponseDto>> updateSkill(@RequestBody SkillRequestDto skillRequestDto) {
        Code code = Code.SKILL_UPDATED;
        return ResponseEntity.status(code.getStatus()).body(
                ApiResponse.<SkillResponseDto>builder()
                        .code(code.getCode())
                        .message(code.getMessage())
                        .data(skillService.updateSkill(skillRequestDto))
                        .build()
        );
    }

    @GetMapping("/skills")
    public ResponseEntity<ApiResponse<List<SkillResponseDto>>> getSkills() {
        Code code = Code.SKILL_FETCHED;
        return ResponseEntity.status(code.getStatus()).body(
                ApiResponse.<List<SkillResponseDto>>builder()
                        .code(code.getCode())
                        .message(code.getMessage())
                        .data(skillService.getSkills())
                        .build()
        );
    }

    @DeleteMapping("/skills")
    public ResponseEntity<ApiResponse<SkillResponseDto>> deleteSkill(@RequestBody SkillRequestDto skillRequestDto) {
        Code code = Code.SKILL_DELETED;
        return ResponseEntity.status(code.getStatus()).body(
                ApiResponse.<SkillResponseDto>builder()
                        .code(code.getCode())
                        .message(code.getMessage())
                        .data(skillService.deleteSkill(skillRequestDto))
                        .build()
        );
    }

    @GetMapping("/skills/{category-name}")
    public ResponseEntity<ApiResponse<SkillResponseDto>> getSkillsByCategoryName(@PathVariable("category-name") String categoryName) {
        Code code = Code.SKILL_FETCHED;
        return ResponseEntity.status(code.getStatus()).body(
                ApiResponse.<SkillResponseDto>builder()
                        .code(code.getCode())
                        .message(code.getMessage())
                        .data(skillService.getSkillByCategoryName(categoryName))
                        .build()
        );
    }
}
