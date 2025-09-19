package io.cloudbytes.storage.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "storage.azure")
public class AzureStorageProperties {
    private String endpoint;
    private String sasToken;
    private String blobContainer;
}
