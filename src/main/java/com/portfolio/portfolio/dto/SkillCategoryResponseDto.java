package com.portfolio.portfolio.dto;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SkillCategoryResponseDto {
    private Long id;
    private String name;
    private String description;
    private Integer displayOrder;
    private Boolean isShow;

}
