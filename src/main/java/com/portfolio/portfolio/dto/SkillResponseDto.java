package com.portfolio.portfolio.dto;

import lombok.*;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class SkillResponseDto {
    private Long id;
    private List<String> skills;
    private List<Integer> proficiency;
    private List<String> icons;
    private List<Boolean> isShow;
    private List<Integer> displayOrder;
    private String category;
}
