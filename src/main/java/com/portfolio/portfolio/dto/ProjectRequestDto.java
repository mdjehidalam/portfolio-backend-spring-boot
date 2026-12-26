package com.portfolio.portfolio.dto;


import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProjectRequestDto {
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
    private Set<String> skills;
    private Set<MultipartFile> images;
}
