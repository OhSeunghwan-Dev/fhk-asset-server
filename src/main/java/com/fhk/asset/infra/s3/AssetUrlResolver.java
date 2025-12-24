package com.fhk.asset.infra.s3;

import com.fhk.asset.config.AssetUrlProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AssetUrlResolver {

    private final AssetUrlProperties properties;

    /**
     * bucket + s3Key -> publicUrl 생성
     * - CDN 도메인이 존재하면 CDN 우선
     * - 없으면 S3 기본 URL 사용
     */
    public String resolveUrl(String bucket, String s3Key) {

        if (properties.cdnBaseUrl() != null && !properties.cdnBaseUrl().isBlank()) {

            String cdn = properties.cdnBaseUrl();
            if (!cdn.endsWith("/")) cdn += "/";

            // 현재는 "cdnBaseUrl + s3Key" 정책
            return cdn + s3Key;
        }

        // region 누락 방지(운영에서 필수로 넣는 걸 권장)
        String region = properties.region();
        if (region == null || region.isBlank()) {
            throw new IllegalStateException("fhk.asset.region is required when cdnBaseUrl is blank");
        }

        return "https://" + bucket + ".s3." + region + ".amazonaws.com/" + s3Key;
    }
}
