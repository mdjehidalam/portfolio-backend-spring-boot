package com.portfolio.portfolio.controller;


import com.portfolio.portfolio.advices.ApiResponse;
import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.dto.SkillCategoryRequestDto;
import com.portfolio.portfolio.dto.SkillCategoryResponseDto;
import com.portfolio.portfolio.service.SkillCategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SkillCategoryController {

    private final SkillCategoryService skillCategoryService;

    public SkillCategoryController(SkillCategoryService skillCategoryService) {
        this.skillCategoryService = skillCategoryService;
    }

    @PostMapping("/skill-categories")
    public ResponseEntity<ApiResponse<SkillCategoryResponseDto>> addSkillCategory(@RequestBody SkillCategoryRequestDto skillCategoryRequestDto) {
        Code code = Code.SKILL_CATEGORY_CREATED;
        return ResponseEntity.status(code.getStatus()).body(
                ApiResponse.<SkillCategoryResponseDto>
                                builder()
                        .code(code.getCode())
                        .message(code.getMessage())
                        .data(skillCategoryService.save(skillCategoryRequestDto))
                        .build()
        );

    }

    @PutMapping("/skill-categories")
    public ResponseEntity<ApiResponse<SkillCategoryResponseDto>> upateSkillCategory(@RequestBody SkillCategoryRequestDto skillCategoryRequestDto) {
        Code code = Code.SKILL_CATEGORY_UPDATED;
        return ResponseEntity.status(code.getStatus()).body(
                ApiResponse.<SkillCategoryResponseDto>builder()
                        .code(code.getCode())
                        .message(code.getMessage())
                        .data(skillCategoryService.update(skillCategoryRequestDto))
                        .build()

        );
    }

    @GetMapping("/skill-categories")
    public ResponseEntity<ApiResponse<List<SkillCategoryResponseDto>>> getAllSkillCategories() {
        Code code = Code.SKILL_CATEGORIES_FETCHED;
        return ResponseEntity.status(code.getStatus()).body(
                ApiResponse.<List<SkillCategoryResponseDto>>
                                builder()
                        .code(code.getCode())
                        .message(code.getMessage())
                        .data(skillCategoryService.findAll())
                        .build()
        );
    }

    @DeleteMapping("/skill-categories/{category-name}")
    public ResponseEntity<ApiResponse<SkillCategoryResponseDto>> skillCategoryDeleteByName(@PathVariable("category-name") String categoryName) {
        Code code = Code.SKILL_CATEGORY_DELETED;
        return ResponseEntity.status(code.getStatus()).body(
                ApiResponse.<SkillCategoryResponseDto>builder()
                        .code(code.getCode())
                        .message(code.getMessage())
                        .data(skillCategoryService.deleteByName(categoryName))
                        .build()
        );
    }

}
