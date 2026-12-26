package com.portfolio.portfolio.dto;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SkillRequestDto {
    private long id;
    private List<String> skills;
    private List<Integer> proficiency;
    private List<String> icons;
    private List<Boolean> isShow;
    private List<Integer> displayOrder;
    private String category;
}
