package com.fhk.asset.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssetRegisterRequestDTO {

    @NotBlank
    private String bucket;

    @NotBlank
    private String s3Key;

    @PositiveOrZero
    private long size;

    @NotBlank
    private String contentType;

    @NotBlank
    private String originalFilename;

    @NotBlank
    private String usageType;

    @NotNull
    private Long ownerId;
}
