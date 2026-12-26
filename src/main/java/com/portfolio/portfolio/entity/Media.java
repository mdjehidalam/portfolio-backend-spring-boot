package com.portfolio.portfolio.entity;



import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "media",
        indexes = {
                @Index(name = "idx_media_resource_type", columnList = "resource_type"),
                @Index(name = "idx_media_created_at", columnList = "created_at")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Media {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Cloudinary identifiers
    @Column(name = "asset_id", unique = true, length = 100)
    private String assetId;

    @Column(name = "public_id", nullable = false, unique = true, length = 255)
    private String publicId;

    // File information
    @Column(name = "original_filename", length = 255)
    private String originalFilename;

    @Column(name = "secure_url", nullable = false, length = 2048)
    private String secureUrl;

    @Column(name = "resource_type", nullable = false, length = 30)
    private String resourceType;

    @Column(name = "delivery_type", length = 30)
    private String deliveryType;

    @Column(length = 30)
    private String format;

    @Column(name = "file_size")
    private Long fileSize;

    // Image / video metadata
    private Integer width;

    private Integer height;

    private Double duration;

    // Cloudinary folder
    @Column(length = 255)
    private String folder;

    @Column(length = 255)
    private String title;

    // Timestamps
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}

