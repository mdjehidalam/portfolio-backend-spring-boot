package com.portfolio.portfolio.controller;

import com.portfolio.portfolio.advices.ApiResponse;
import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.entity.SocialMedia;
import com.portfolio.portfolio.service.SocialMediaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SocialMediaController {
    private final SocialMediaService socialMediaService;

    public SocialMediaController(SocialMediaService socialMediaService) {
        this.socialMediaService = socialMediaService;
    }

    @PostMapping("/social-media")
    public ResponseEntity<ApiResponse<SocialMedia>> save(@RequestBody SocialMedia socialMedia) {
        Code code = Code.SOCIAL_MEDIA_CREATED;
        return ResponseEntity.status(code.getStatus())
                .body(
                        ApiResponse.<SocialMedia>builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(socialMediaService.add(socialMedia))
                                .build()
                );

    }

    @PutMapping("social-media")
    public ResponseEntity<ApiResponse<SocialMedia>> update(@RequestBody SocialMedia socialMedia) {
        Code code = Code.SOCIAL_MEDIA_UPDATED;
        return ResponseEntity.status(code.getStatus())
                .body(
                        ApiResponse.<SocialMedia>builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(socialMediaService.update(socialMedia))
                                .build()
                );

    }

    @DeleteMapping("/social-media/{id}")
    public ResponseEntity<ApiResponse<SocialMedia>> delete(@PathVariable("id") Long id) {
        Code code = Code.SOCIAL_MEDIA_DELETED;
        return ResponseEntity.status(code.getStatus())
                .body(
                        ApiResponse.<SocialMedia>builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(socialMediaService.deleteById(id))
                                .build()
                );
    }

    @GetMapping("/social-media")
    public ResponseEntity<ApiResponse<List<SocialMedia>>> findAll(@RequestParam("id") Long id) {
        Code code = Code.SOCIAL_MEDIA_FETCHED;
        return ResponseEntity.status(code.getStatus())
                .body(
                        ApiResponse.<List<SocialMedia>>builder()
                                .code(code.getCode())
                                .message(code.getMessage())
                                .data(socialMediaService.findAll())
                                .build()
                );
    }
}
