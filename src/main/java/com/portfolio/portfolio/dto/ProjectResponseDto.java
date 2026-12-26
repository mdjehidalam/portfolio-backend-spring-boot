package com.portfolio.portfolio.dto;


import com.portfolio.portfolio.utils.ProjectResponseHelpDto;
import lombok.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProjectResponseDto {
    private Long id;
    private String videoUrl;
    private String name;
    private String description;
    private Boolean isShow;
    private Integer displayOrder;
    private String githubUrl;
    private String liveUrl;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<ProjectResponseHelpDto> skills;
    private Set<String> images;
}
