package com.portfolio.portfolio.dto;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDto {
    private long id;
    private String name;
    private String username;
    private String header;
    private String about;
    private String email;
    private String mobileNo;
    private String password;
    private MultipartFile image;
}
