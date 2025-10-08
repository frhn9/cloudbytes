package io.cloudbytes.storage.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "storage.aws.s3")
public class AwsS3StorageProperties {
    private String region;
    private String accessKey;
    private String secretKey;
    private String bucket;
    private String bucketName;
    private String keyPrefix;
}
