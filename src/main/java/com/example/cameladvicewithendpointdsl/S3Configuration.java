package com.example.cameladvicewithendpointdsl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

import java.net.URI;

import static software.amazon.awssdk.auth.credentials.StaticCredentialsProvider.create;
import static software.amazon.awssdk.services.s3.S3Client.builder;

@Configuration
@EnableConfigurationProperties(S3Properties.class)
public class S3Configuration {
    private static final Logger LOGGER = LoggerFactory.getLogger(S3Configuration.class);

    @Bean(name = "outgoingS3Client")
    S3Client s3ClientOutgoing(S3Properties props) {
        var credentials = props.outgoingHub();
        LOGGER.info("Creating S3 client with region: {}, endpoint: {}, user: {}", credentials.region(), credentials.endpoint(), credentials.accessKey());
        return builder()
                .region(Region.of(credentials.region()))
                .endpointOverride(URI.create(credentials.endpoint()))
                .forcePathStyle(true)
                .credentialsProvider(create(AwsBasicCredentials.create(credentials.accessKey(), credentials.secretKey())))
                .build();
    }

    @Bean(name = "incomingS3Client")
    S3Client s3ClientIncoming(S3Properties props) {
        var credentials = props.incomingHub();
        LOGGER.info("Creating S3 client with region: {}, endpoint: {}, user: {}", credentials.region(), credentials.endpoint(), credentials.accessKey());
        return builder()
                .region(Region.of(credentials.region()))
                .endpointOverride(URI.create(credentials.endpoint()))
                .forcePathStyle(true)
                .credentialsProvider(create(AwsBasicCredentials.create(credentials.accessKey(), credentials.secretKey())))
                .build();
    }
}
