package com.portfolio.portfolio.controller;

import com.portfolio.portfolio.advices.ApiResponse;
import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.dto.UserRequestDto;
import com.portfolio.portfolio.dto.UserResponseDto;
import com.portfolio.portfolio.service.UserService;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     *
     * @param userRequestDto
     * @return CustomStatusCode,Message, And data where data is UserResponseDto
     * Create User if not exits any user
     */
    @PostMapping(
            value = "/users",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )

    public ResponseEntity<ApiResponse<UserResponseDto>> registerUser(
            @ModelAttribute UserRequestDto userRequestDto) {
        Code code = Code.USER_CREATED;
        return ResponseEntity
                .status(code.getStatus())
                .body(
                        ApiResponse.<UserResponseDto>
                                        builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(userService.register(userRequestDto))
                                .build()
                );
    }

    /**
     * status already fetch with customize code
     *
     * @return UserResponseDto
     */

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<UserResponseDto>> getUser() {
        Code code = Code.USER_FETCHED;
        return ResponseEntity
                .status(code.getStatus())
                .body(ApiResponse.<UserResponseDto>
                                builder()
                        .code(code.getCode())
                        .message(code.getMessage())
                        .data(userService.getUser())
                        .build());
    }

    @PutMapping(
            value = "/users",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ApiResponse<UserResponseDto>> updateUser(@ModelAttribute UserRequestDto userRequestDto) {
        Code code = Code.USER_UPDATED;
        return ResponseEntity
                .status(code.getStatus())
                .body(
                        ApiResponse.<UserResponseDto>builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(userService.update(userRequestDto))
                                .build()
                );
    }
}
