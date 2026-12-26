package com.portfolio.portfolio.dto;


import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {
    private Long id;
    private String name;
    private String header;
    private String about;
    private String email;
    private String mobileNo;
    private String secureURL;

    @Builder
    @Setter
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SkillCategoryResponseDto {
        private String name;
        private String description;
        private Integer displayOrder;
        private Boolean isShow;
    }
}
