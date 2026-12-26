package com.portfolio.portfolio.controller;


import com.portfolio.portfolio.advices.ApiResponse;
import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.entity.Media;
import com.portfolio.portfolio.service.MediaService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * REST controller responsible for managing media resources.
 *
 * <p>Provides endpoints for uploading, retrieving and deleting
 * images, videos and documents stored in Cloudinary.</p>
 *
 * <p>Media metadata is maintained in the application's database.</p>
 *
 * @author Portfolio Application
 * @since 1.0
 */
@RestController
@RequestMapping("/api/media")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService mediaService;

    /**
     * Uploads a single media file to Cloudinary.
     *
     * @param file media file to upload
     * @return uploaded media details with HTTP 201 CREATED
     */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<Media>> upload(
            @RequestPart("media") MultipartFile file) {

        Media media = mediaService.upload(file);

        Code code = Code.MEDIA_UPLOADED;

        return ResponseEntity.status(code.getStatus())
                .body(new ApiResponse<>(
                        code.getCode(),
                        code.getMessage(),
                        media
                ));
    }

    /**
     * Uploads multiple media files in a single request.
     *
     * @param files list of media files to upload
     * @return list of uploaded media details with HTTP 201 CREATED
     */
    @PostMapping(
            value = "/multiple",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ApiResponse<List<Media>>> uploadMultiple(
            @RequestParam("files") List<MultipartFile> files) {

        List<Media> mediaList = mediaService.uploadMultiple(files);

        Code code = Code.MEDIA_UPLOADED;

        return ResponseEntity.status(code.getStatus())
                .body(new ApiResponse<>(
                        code.getCode(),
                        "All media uploaded successfully",
                        mediaList
                ));
    }

    /**
     * Retrieves all uploaded media records.
     *
     * @return list of media records with HTTP 200 OK
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<Media>>> getAll() {

        List<Media> mediaList = mediaService.getAll();

        Code code = Code.ALL_MEDIA_FETCHED;

        return ResponseEntity.status(code.getStatus())
                .body(new ApiResponse<>(
                        code.getCode(),
                        code.getMessage(),
                        mediaList
                ));
    }

    /**
     * Retrieves a media record using its database ID.
     *
     * @param id unique database ID of the media
     * @return media details with HTTP 200 OK
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Media>> getById(
            @PathVariable Long id) {

        Media media = mediaService.getById(id);

        Code code = Code.MEDIA_FETCHED;

        return ResponseEntity.status(code.getStatus())
                .body(new ApiResponse<>(
                        code.getCode(),
                        code.getMessage(),
                        media
                ));
    }

    /**
     * Deletes a media resource using its database ID.
     *
     * @param id unique database ID of the media
     * @return deletion confirmation with HTTP 200 OK
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteById(
            @PathVariable Long id) {

        mediaService.delete(id);

        Code code = Code.MEDIA_DELETED;

        return ResponseEntity.status(code.getStatus())
                .body(new ApiResponse<>(
                        code.getCode(),
                        code.getMessage(),
                        null
                ));
    }

    /**
     * Deletes a media resource using its Cloudinary public ID.
     *
     * @param publicId unique Cloudinary public ID
     * @return deletion confirmation with HTTP 200 OK
     */
    @DeleteMapping("/public-id")
    public ResponseEntity<ApiResponse<Void>> deleteByPublicId(
            @RequestParam String publicId) {

        mediaService.deleteByPublicId(publicId);

        Code code = Code.MEDIA_DELETED;

        return ResponseEntity.status(code.getStatus())
                .body(new ApiResponse<>(
                        code.getCode(),
                        code.getMessage(),
                        null
                ));
    }

    /**
     * Deletes multiple media resources using their Cloudinary public IDs.
     *
     * @param publicIds list of Cloudinary public IDs
     * @return deletion confirmation with HTTP 200 OK
     */
    @DeleteMapping("/multiple")
    public ResponseEntity<ApiResponse<Void>> deleteMultiple(
            @RequestBody List<String> publicIds) {

        mediaService.deleteAllByPublicIds(publicIds);

        Code code = Code.MEDIA_DELETED;

        return ResponseEntity.status(code.getStatus())
                .body(new ApiResponse<>(
                        code.getCode(),
                        "Media deleted successfully",
                        null
                ));
    }
}

