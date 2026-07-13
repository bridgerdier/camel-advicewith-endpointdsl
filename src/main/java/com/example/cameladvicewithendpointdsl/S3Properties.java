package com.example.cameladvicewithendpointdsl;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.s3")
public record S3Properties(
        S3Credentials outgoingHub,
        S3Credentials incomingHub
) {
    public record S3Credentials(
            String region,
            String endpoint,
            String accessKey,
            String secretKey
    ) {}
}
