package com.fhk.asset.dto;

public record AssetResponseDTO(
        Long id,
        String bucket,
        String s3key,
        String url
) {}
