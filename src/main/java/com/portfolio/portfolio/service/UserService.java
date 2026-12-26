package com.portfolio.portfolio.service;

import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.dto.UserRequestDto;
import com.portfolio.portfolio.dto.UserResponseDto;
import com.portfolio.portfolio.entity.User;
import com.portfolio.portfolio.exception.customException.AlreadyFoundException;
import com.portfolio.portfolio.exception.customException.CustomException;
import com.portfolio.portfolio.exception.customException.NotFoundCustomException;
import com.portfolio.portfolio.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final MediaService mediaService;


    public UserService(UserRepository userRepository, MediaService mediaService) {
        this.userRepository = userRepository;
        this.mediaService = mediaService;
    }

    private User mapUserRequestDtoToUser(UserRequestDto userRequestDto) {
        return User
                .builder()
                .name(userRequestDto.getName())
                .password(userRequestDto.getPassword())
                .email(userRequestDto.getEmail())
                .username(userRequestDto.getUsername())
                .about(userRequestDto.getAbout())
                .header(userRequestDto.getHeader())
                .mobileNo(userRequestDto.getMobileNo())
                .build();
    }

    private UserResponseDto mapUserToUserResponseDto(User user) {
        return UserResponseDto
                .builder()
                .name(user.getName())
                .about(user.getAbout())
                .header(user.getHeader())
                .mobileNo(user.getMobileNo())
                .email(user.getEmail())
                .secureURL(user.getMedia() != null ? user.getMedia().getSecureUrl() : null)
                .build();
    }

    @Transactional
    public UserResponseDto register(UserRequestDto userRequestDto) {
        List<User> list = userRepository.findAll();
        if (list.size() > 0) {
            throw new AlreadyFoundException("User already exists", Code.USER_ALREADY_EXISTS);
        }

        User user = mapUserRequestDtoToUser(userRequestDto);
        user.setMedia(mediaService.upload(userRequestDto.getImage()));

        return mapUserToUserResponseDto(userRepository.save(mapUserRequestDtoToUser(userRequestDto)));
    }

    public UserResponseDto getUser() {
        User user = userRepository.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() ->
                        new NotFoundCustomException("User not found", Code.USER_FETCHED)
                );

        return mapUserToUserResponseDto(user);
    }

    public UserResponseDto update(UserRequestDto userRequestDto) {

        User user = userRepository.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() -> new CustomException(
                        "User not found",
                        Code.NOT_FOUND
                ));

        // Update existing user fields
        if (userRequestDto.getImage() != null) {
            if (user.getMedia() != null) {
                mediaService.delete(user.getMedia().getId());

            }
            user.setMedia(mediaService.upload(userRequestDto.getImage()));
        }

        user.setName(userRequestDto.getName());
        user.setUsername(userRequestDto.getUsername());
        user.setEmail(userRequestDto.getEmail());
        user.setAbout(userRequestDto.getAbout());
        user.setHeader(userRequestDto.getHeader());
        user.setMobileNo(userRequestDto.getMobileNo());


        User updatedUser = userRepository.save(user);

        return mapUserToUserResponseDto(updatedUser);
    }


}

