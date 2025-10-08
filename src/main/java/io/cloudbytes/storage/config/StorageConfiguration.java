package io.cloudbytes.storage.config;

import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobServiceClientBuilder;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import io.cloudbytes.storage.enums.Platform;
import io.cloudbytes.storage.service.StorageService;
import io.cloudbytes.storage.service.impl.AwsS3StorageService;
import io.cloudbytes.storage.service.impl.AzureStorageService;
import io.cloudbytes.storage.service.impl.GcsStorageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.EnvironmentVariableCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

@Slf4j
@Configuration
public class StorageConfiguration {

    @Bean
    @ConditionalOnProperty(prefix = "storage.azure", name = "endpoint")
    public AzureStorageService azureStorageService(AzureStorageProperties azureProps) {
        log.info("Azure Storage Service bean created.");
        
        BlobContainerClient client = new BlobServiceClientBuilder()
                .endpoint(azureProps.getEndpoint())
                .sasToken(azureProps.getSasToken())
                .buildClient()
                .getBlobContainerClient(azureProps.getBlobContainer());

        return new AzureStorageService(client);
    }

    @Bean
    @ConditionalOnProperty(prefix = "storage.aws.s3", name = "access-key")
    public AwsS3StorageService awsS3StorageService(AwsS3StorageProperties awsProps) {
        log.info("AWS S3 Storage Service bean created.");
        S3Client client = S3Client.builder()
                .region(Region.of(awsProps.getRegion()))
                .credentialsProvider(EnvironmentVariableCredentialsProvider.create())
                .build();

        return new AwsS3StorageService(client, awsProps.getBucketName(), awsProps.getKeyPrefix());
    }

    @Bean
    @ConditionalOnProperty(prefix = "storage.gcs", name = "project-id")
    public GcsStorageService gcsStorageService(GcsStorageProperties gcsPops) {
        log.info("GCS Storage Service bean created.");
        Storage storage = StorageOptions.getDefaultInstance().getService();

        return new GcsStorageService(storage, gcsPops.getBucketName());
    }

    @Bean
    public StorageService storageService(
            @Value("${storage.provider}") String provider,
            @Autowired(required = false) AzureStorageService azureStorage,
            @Autowired(required = false) AwsS3StorageService awsStorage,
            @Autowired(required = false) GcsStorageService gcsStorage
    ) {
        Platform platform = Platform.getValue(provider);
        log.info("Selecting storage provider: {}", provider);
        return switch (platform) {
            case AZURE -> {
                if (azureStorage == null) {
                    throw new IllegalStateException("Azure storage requested but not configured.");
                }

                log.info("Azure Storage Service enabled and configured.");
                yield azureStorage;
            }
            case AWS_S3 -> {
                if (awsStorage == null) {
                    throw new IllegalStateException("AWS storage requested but not configured.");
                }

                log.info("AWS S3 Storage Service enabled and configured.");
                yield awsStorage;
            }
            case GOOGLE_CLOUD_STORAGE -> {
                if (gcsStorage == null) {
                    throw new IllegalStateException("GCS storage requested but not configured.");
                }

                log.info("GCS Storage Service enabled and configured.");
                yield gcsStorage;
            }
        };
    }

}
