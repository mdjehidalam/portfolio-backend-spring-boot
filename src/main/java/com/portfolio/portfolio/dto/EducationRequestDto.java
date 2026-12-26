package com.portfolio.portfolio.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EducationRequestDto {
    private Long id;

    private String name;

    private String description;

    private String boardName;

    private LocalDate passingDate;

    private LocalDate startDate;
    private Float percentage;

    private Boolean isShow;

    private Integer displayOrder;
}
