package com.fhk.asset.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "fhk.asset")
public record AssetUrlProperties(
        String cdnBaseUrl,
        String region
) {}
