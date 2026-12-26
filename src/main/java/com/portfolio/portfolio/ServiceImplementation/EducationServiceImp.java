package com.portfolio.portfolio.ServiceImplementation;

import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.dto.EducationRequestDto;
import com.portfolio.portfolio.dto.EducationResponseDto;
import com.portfolio.portfolio.entity.Education;
import com.portfolio.portfolio.exception.customException.CustomException;
import com.portfolio.portfolio.repository.EducationRepository;
import com.portfolio.portfolio.service.EducationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service

public class EducationServiceImp implements EducationService {
    private final EducationRepository educationRepository;

    public EducationServiceImp(EducationRepository educationRepository) {
        this.educationRepository = educationRepository;
    }

    @Override
    public EducationResponseDto add(EducationRequestDto educationRequestDto) {
        if (educationRequestDto == null || educationRequestDto.getName().isBlank()) {
            throw new CustomException(
                    "invalid details of Education",
                    Code.EDUCATION_INVALID_DETAILS
            );
        }
        if (educationRepository.findByNameIgnoreCase(educationRequestDto.getName().trim()).isPresent()) {
            throw new CustomException(
                    "Already Exist",
                    Code.EDUCATION_ALREADY_EXISTS
            );
        }
        return mapEducationToEducationResponseDto(
                educationRepository.save(
                        mapEducationRequestDtoToEducation(educationRequestDto)
                )
        );
    }

    @Transactional
    @Override
    public EducationResponseDto update(EducationRequestDto dto) {

        // 1. Validate request
        if (dto == null ||
                dto.getId() == null ||
                dto.getName() == null ||
                dto.getName().isBlank()) {

            throw new CustomException(
                    "Invalid education details",
                    Code.EDUCATION_INVALID_DETAILS
            );
        }

        // 2. Fetch existing education
        Education education = educationRepository.findById(dto.getId())
                .orElseThrow(() ->
                        new CustomException(
                                "School/College not found",
                                Code.EDUCATION_NOT_FOUND
                        )
                );

        String newName = dto.getName().trim();

        // 3. Check duplicate name
        if (!education.getName().equalsIgnoreCase(newName) &&
                educationRepository.findByNameIgnoreCase(newName).isPresent()) {

            throw new CustomException(
                    "Education Name Already Exists",
                    Code.EDUCATION_ALREADY_EXISTS
            );
        }

        // 4. Update existing entity
        education.setName(newName);
        education.setDescription(dto.getDescription());
        education.setBoardName(dto.getBoardName());
        education.setPassingDate(dto.getPassingDate());
        education.setStartDate(dto.getStartDate());
        education.setPercentage(dto.getPercentage());
        education.setIsShow(dto.getIsShow());
        education.setDisplayOrder(dto.getDisplayOrder());

        // 5. Save and return
        Education updatedEducation = educationRepository.save(education);

        return mapEducationToEducationResponseDto(updatedEducation);
    }


    @Override
    public List<EducationResponseDto> findAll() {
        List<Education> educations = educationRepository.findAll();
        List<EducationResponseDto> responseDtos = new ArrayList<>();
        for (Education education : educations) {
            responseDtos.add(mapEducationToEducationResponseDto(education));
        }
        return responseDtos;
    }

    @Override
    public EducationResponseDto getEducationById(Long id) {
        if (id == null) {
            throw new CustomException("Invalid ID", Code.BAD_REQUEST);
        }
        Education education = educationRepository.findById(id)
                .orElseThrow(() -> new CustomException(
                        "School/College not found",
                        Code.EDUCATION_NOT_FOUND
                ));
        return mapEducationToEducationResponseDto(education);
    }

    @Transactional
    @Override
    public EducationResponseDto deleteById(Long id) {
        if (id == null) {
            throw new CustomException("Id is Missing", Code.BAD_REQUEST);
        }
        return mapEducationToEducationResponseDto(
                educationRepository
                        .findById(id)
                        .orElseThrow(
                                () -> new CustomException(
                                        "Education not found",
                                        Code.EDUCATION_NOT_FOUND)
                        )
        );
    }


    private Education mapEducationRequestDtoToEducation(EducationRequestDto educationRequestDto) {
        if (educationRequestDto == null)
            throw new CustomException("empty body of eduation", Code.BAD_REQUEST);
        if (
                educationRequestDto.getName() == null || educationRequestDto.getName().isEmpty()
        ) throw new CustomException("School or College name is Empty", Code.EDUCATION_INVALID_DETAILS);

        return Education.builder()
                .name(educationRequestDto.getName().trim())
                .boardName(educationRequestDto.getBoardName().trim())
                .description(educationRequestDto.getDescription())
                .percentage(educationRequestDto.getPercentage())
                .isShow(educationRequestDto.getIsShow())
                .startDate(educationRequestDto.getStartDate())
                .passingDate(educationRequestDto.getPassingDate())
                .displayOrder(educationRequestDto.getDisplayOrder() == null ?
                        0 : educationRequestDto.getDisplayOrder())

                .build();

    }

    private EducationResponseDto mapEducationToEducationResponseDto(Education education) {
        if (education == null)
            throw new CustomException("empty body of education", Code.EDUCATION_INVALID_DETAILS);
        return EducationResponseDto.builder()
                .id(education.getId())
                .name(education.getName())
                .boardName(education.getBoardName())
                .description(education.getDescription())
                .percentage(education.getPercentage())
                .displayOrder(education.getDisplayOrder())
                .isShow(education.getIsShow())
                .startDate(education.getStartDate())
                .passingDate(education.getPassingDate())
                .updatedAt(education.getUpdatedAt())
                .createdAt(education.getCreatedAt())
                .build();
    }

}



