package io.cloudbytes.storage.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "storage.gcs")
public class GcsStorageProperties {
    private String projectId;
    private String bucketName;
}
