package com.portfolio.portfolio.service;

import com.portfolio.portfolio.dto.EducationRequestDto;
import com.portfolio.portfolio.dto.EducationResponseDto;

import java.util.List;

public interface EducationService {
    EducationResponseDto add(EducationRequestDto educationRequestDto);

    EducationResponseDto update(EducationRequestDto educationRequestDto);

    EducationResponseDto deleteById(Long id);

    EducationResponseDto getEducationById(Long id);

    List<EducationResponseDto> findAll();
}
