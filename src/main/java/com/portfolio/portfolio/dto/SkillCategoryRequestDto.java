package com.portfolio.portfolio.dto;


import lombok.*;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SkillCategoryRequestDto {
    private Long id;
    private String name;
    private String description;
    private Integer displayOrder;
    private Boolean isShow;
}
