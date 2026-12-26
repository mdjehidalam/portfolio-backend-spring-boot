package com.portfolio.portfolio.controller;

import com.portfolio.portfolio.advices.ApiResponse;
import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.dto.EducationRequestDto;
import com.portfolio.portfolio.dto.EducationResponseDto;
import com.portfolio.portfolio.service.EducationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EducationController {
    private final EducationService educationService;

    public EducationController(EducationService educationService) {
        this.educationService = educationService;
    }

    @PostMapping("/educations")
    public ResponseEntity<ApiResponse<EducationResponseDto>> saveEducation(@RequestBody EducationRequestDto educationRequestDto) {
        Code code = Code.EDUCATION_CREATED;
        return ResponseEntity.status(code.getStatus())
                .body(
                        ApiResponse.<EducationResponseDto>builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(educationService.add(educationRequestDto))
                                .build()
                );
    }

    @PutMapping("/educations")
    public ResponseEntity<ApiResponse<EducationResponseDto>> updateEducation(@RequestBody EducationRequestDto educationRequestDto) {
        Code code = Code.EDUCATION_UPDATED;
        return ResponseEntity.status(code.getStatus())
                .body(
                        ApiResponse.<EducationResponseDto>builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(educationService.update(educationRequestDto))
                                .build()
                );
    }

    @GetMapping("/educations/{id}")
    public ResponseEntity<ApiResponse<EducationResponseDto>> findBySchoolName(@PathVariable("id") Long id) {
        Code code = Code.EDUCATION_FETCHED;
        return ResponseEntity.status(code.getStatus())
                .body(
                        ApiResponse.<EducationResponseDto>builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(educationService.getEducationById(id))
                                .build()
                );
    }


    @GetMapping("/educations")
    public ResponseEntity<ApiResponse<List<EducationResponseDto>>> findAll() {
        Code code = Code.EDUCATION_LIST_FETCHED;
        return ResponseEntity.status(code.getStatus()).body(
                ApiResponse.<List<EducationResponseDto>>builder()
                        .code(code.getCode())
                        .message(code.getMessage())
                        .data(educationService.findAll())
                        .build()
        );

    }

    @DeleteMapping("/educations/{id}")
    public ResponseEntity<ApiResponse<EducationResponseDto>> deleteEducation(@PathVariable("id") Long id) {
        Code code = Code.EDUCATION_DELETED;
        return ResponseEntity.status(code.getStatus())
                .body(
                        ApiResponse.<EducationResponseDto>builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(educationService.deleteById(id))
                                .build()
                );
    }

}
