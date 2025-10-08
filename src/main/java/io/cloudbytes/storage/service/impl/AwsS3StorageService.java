package io.cloudbytes.storage.service.impl;

import io.cloudbytes.storage.enums.Platform;
import io.cloudbytes.storage.service.StorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

@Slf4j
@Service
@RequiredArgsConstructor
public class AwsS3StorageService implements StorageService {

    private final S3Client client;
    private final String bucketName;
    private final String keyPrefix;

    @Override
    public void upload(MultipartFile file) {
        try {
            InputStream inputStream = file.getInputStream();
            try (inputStream) {
                String key = keyPrefix + file.getOriginalFilename();
                PutObjectRequest request = PutObjectRequest.builder()
                        .bucket(bucketName)
                        .key(key)
                        .build();
                client.putObject(request, RequestBody.fromInputStream(inputStream, file.getSize()));
                log.info("File uploaded successfully to bucket: {}, key: {}", bucketName, key);
            }
        } catch (IOException e) {
            log.error("Error uploading file to S3", e);
            throw new RuntimeException("Failed to upload file to S3", e);
        }
    }

    @Override
    public void upload(File file) {
        String key = keyPrefix + file.getName();
        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .build();
        client.putObject(request, RequestBody.fromFile(file));
        log.info("File uploaded successfully to bucket: {}, key: {}", bucketName, key);
    }

    @Override
    public void delete(String bucketName, String key) {
        // TODO: Implement AWS S3 delete logic
    }

    @Override
    public void update(String bucketName, String key, InputStream inputStream) {
        // TODO: Implement AWS S3 update logic
    }

    @Override
    public Platform getPlatform() {
        return Platform.AWS_S3;
    }
}
