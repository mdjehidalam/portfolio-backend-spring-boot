package com.portfolio.portfolio.utils;

import lombok.*;

import java.util.List;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ProjectResponseHelpDto {
    private String categoryName;
    private List<String> skills;
}
