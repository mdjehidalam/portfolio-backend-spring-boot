package com.portfolio.portfolio.ServiceImplementation;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.portfolio.portfolio.advices.Code;
import com.portfolio.portfolio.entity.Media;

import com.portfolio.portfolio.exception.customException.CustomException;
import com.portfolio.portfolio.repository.MediaRepository;
import com.portfolio.portfolio.service.MediaService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MediaServiceImpl implements MediaService {

    private static final long MAX_FILE_SIZE = 50 * 1024 * 1024;
    private static final List<String> ALLOWED_TYPES = List.of(
            "image/jpeg",
            "image/png",
            "image/webp",
            "image/gif",
            "video/mp4",
            "video/webm",
            "application/pdf"
    );
    private final Cloudinary cloudinary;
    private final MediaRepository mediaRepository;

    @Override
    public Media upload(MultipartFile file) {

        validateFile(file);

        try {
            Map<?, ?> result = cloudinary.uploader().upload(
                    file.getBytes(),
                    ObjectUtils.asMap(
                            "resource_type", "auto",
                            "folder", "portfolio"
                    )
            );

            Media media = new Media();

            media.setAssetId((String) result.get("asset_id"));
            media.setPublicId((String) result.get("public_id"));
            media.setOriginalFilename(file.getOriginalFilename());
            media.setSecureUrl((String) result.get("secure_url"));
            media.setResourceType((String) result.get("resource_type"));
            media.setDeliveryType((String) result.get("type"));
            media.setFormat((String) result.get("format"));
            media.setFileSize(((Number) result.get("bytes")).longValue());
            media.setWidth(toInteger(result.get("width")));
            media.setHeight(toInteger(result.get("height")));
            media.setDuration(toDouble(result.get("duration")));
            media.setFolder((String) result.get("folder"));

            try {
                return mediaRepository.save(media);
            } catch (RuntimeException exception) {
                cleanupCloudinaryAsset(media);
                throw exception;
            }

        } catch (IOException exception) {
            throw new CustomException(
                    "Unable to upload media to Cloudinary",
                    Code.MEDIA_UPLOAD_FAILED
            );
        } catch (CustomException exception) {
            throw exception;
        } catch (Exception exception) {
            throw new CustomException(
                    "Media upload failed",
                    Code.MEDIA_UPLOAD_FAILED
            );
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Media getById(Long id) {

        return mediaRepository.findById(id)
                .orElseThrow(() -> new CustomException(
                        "Media not found with ID: " + id,
                        Code.MEDIA_NOT_FOUND
                ));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Media> getAll() {
        return mediaRepository.findAll();
    }

    /**
     *
     * @param id this come from database
     */
    @Override
    @Transactional
    public void delete(Long id) {

        Media media = getById(id);

        try {
            Map<?, ?> result = cloudinary.uploader().destroy(
                    media.getPublicId(),
                    ObjectUtils.asMap(
                            "resource_type", media.getResourceType(),
                            "type", media.getDeliveryType()
                    )
            );

//            if (!"ok".equals(result.get("result"))) {
//                throw new CustomException(
//                        "Unable to delete media from Cloudinary",
//                        Code.MEDIA_DELETE_FAILED
//                );
//            }

            mediaRepository.delete(media);

        } catch (IOException exception) {
            throw new CustomException(
                    "Cloudinary deletion failed",
                    Code.MEDIA_DELETE_FAILED
            );
        }
    }

    private void validateFile(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new CustomException(
                    "Please select a file",
                    Code.INVALID_MEDIA_FILE
            );
        }

        if (file.getSize() > MAX_FILE_SIZE) {
            throw new CustomException(
                    "File size must not exceed 50 MB",
                    Code.MEDIA_SIZE_EXCEEDED
            );
        }

        String contentType = file.getContentType();

        if (contentType == null || !ALLOWED_TYPES.contains(contentType)) {
            throw new CustomException(
                    "Unsupported media file type",
                    Code.UNSUPPORTED_MEDIA_TYPE
            );
        }
    }

    private Integer toInteger(Object value) {
        return value instanceof Number number
                ? number.intValue()
                : null;
    }

    private Double toDouble(Object value) {
        return value instanceof Number number
                ? number.doubleValue()
                : null;
    }

    private void cleanupCloudinaryAsset(Media media) {
        try {
            cloudinary.uploader().destroy(
                    media.getPublicId(),
                    ObjectUtils.asMap(
                            "resource_type", media.getResourceType(),
                            "type", media.getDeliveryType()
                    )
            );
        } catch (Exception exception) {
            // Log cleanup failure; do not hide the original database error.
        }
    }

    @Override
    @Transactional
    public void deleteByPublicId(String publicId) {

        Media media = mediaRepository.findByPublicId(publicId)
                .orElseThrow(() -> new CustomException(
                        "Media not found",
                        Code.MEDIA_NOT_FOUND
                ));

        try {
            Map<?, ?> result = cloudinary.uploader().destroy(
                    media.getPublicId(),
                    ObjectUtils.asMap(
                            "resource_type", media.getResourceType(),
                            "type", media.getDeliveryType()
                    )
            );

            if (!"ok".equals(result.get("result"))) {
                throw new CustomException(
                        "Unable to delete media from Cloudinary",
                        Code.MEDIA_DELETE_FAILED
                );
            }

            mediaRepository.delete(media);

        } catch (IOException exception) {
            throw new CustomException(
                    "Cloudinary deletion failed",
                    Code.MEDIA_DELETE_FAILED
            );
        }
    }

    @Override
    public void deleteAllByPublicIds(List<String> publicIds) {

        if (publicIds == null || publicIds.isEmpty()) {
            throw new CustomException(
                    "Public IDs are required",
                    Code.INVALID_MEDIA_FILE
            );
        }

        for (String publicId : publicIds) {
            deleteByPublicId(publicId);
        }
    }

    @Override
    public List<Media> uploadMultiple(List<MultipartFile> files) {

        if (files == null || files.isEmpty()) {
            throw new CustomException(
                    "Please select at least one image",
                    Code.INVALID_MEDIA_FILE
            );
        }

        // Maximum 10 files per request
        if (files.size() > 10) {
            throw new CustomException(
                    "You can upload a maximum of 10 files at once",
                    Code.INVALID_MEDIA_FILE
            );
        }

        return files.stream()
                .map(this::upload)
                .toList();
    }
}
