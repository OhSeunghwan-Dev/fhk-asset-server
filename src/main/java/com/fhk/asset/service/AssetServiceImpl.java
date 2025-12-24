package com.fhk.asset.service;

import com.fhk.asset.domain.asset.AssetEntity;
import com.fhk.asset.domain.asset.AssetRepository;
import com.fhk.asset.domain.asset.AssetStatus;
import com.fhk.asset.dto.AssetRegisterRequestDTO;
import com.fhk.asset.dto.AssetResponseDTO;
import com.fhk.asset.infra.s3.AssetUrlResolver;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AssetServiceImpl implements AssetService {

    private final AssetRepository assetRepository;

    private final AssetUrlResolver urlResolver;

    @Override
    @Transactional
    public AssetResponseDTO register(AssetRegisterRequestDTO req) {

        // idempotent register
        AssetEntity entity = assetRepository
                .findByBucketAndS3Key(req.getBucket(), req.getS3Key())
                .filter(e -> e.getStatus() == AssetStatus.ACTIVE)
                .orElseGet(() -> assetRepository.save(
                        AssetEntity.builder()
                                .bucket(req.getBucket())
                                .s3Key(req.getS3Key())
                                .size(req.getSize())
                                .contentType(req.getContentType())
                                .originalFilename(req.getOriginalFilename())
                                .usageType(req.getUsageType())
                                .ownerId(req.getOwnerId())
                                .build()
                ));

        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public AssetResponseDTO get(Long id) {

        AssetEntity e = assetRepository.findById(id)
                .filter(asset -> asset.getStatus() == AssetStatus.ACTIVE)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Asset not found")
                );

        return toResponse(e);
    }

    @Override
    @Transactional
    public void delete(Long id) {

        AssetEntity e = assetRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Asset not found")
                );

        if (e.getStatus() == AssetStatus.DELETED) {
            return; // idempotent delete
        }

        e.softDelete(LocalDateTime.now());
    }

    private AssetResponseDTO toResponse(AssetEntity e) {
        return new AssetResponseDTO(
                e.getId(),
                e.getBucket(),
                e.getS3Key(),
                urlResolver.resolveUrl(e.getBucket(), e.getS3Key())
        );
    }
}
