package com.fhk.asset.domain.asset;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "asset",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_asset_bucket_s3_key", columnNames = {"bucket", "s3_key"})
        },
        indexes = {
                @Index(name = "ix_asset_owner_usage", columnList = "owner_id, usage_type"),
                @Index(name = "ix_asset_bucket_key", columnList = "bucket, s3_key")
        }
)
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssetEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bucket", nullable = false, length = 100)
    private String bucket;

    /** S3 Object Key */
    @Column(name = "s3_key", nullable = false, length = 512)
    private String s3Key;

    @Column(name = "size", nullable = false)
    private long size;

    @Column(name = "content_type", nullable = false, length = 128)
    private String contentType;

    @Column(name = "original_filename", nullable = false, length = 255)
    private String originalFilename;

    @Column(name = "usage_type", nullable = false, length = 50)
    private String usageType;

    @Column(name = "owner_id")
    private Long ownerId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private AssetStatus status = AssetStatus.ACTIVE;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    public void softDelete(LocalDateTime now) {
        this.status = AssetStatus.DELETED;
        this.deletedAt = now;
    }
}