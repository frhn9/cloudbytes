package io.cloudbytes.storage.service.impl;

import io.cloudbytes.storage.enums.Platform;
import io.cloudbytes.storage.service.StorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.S3Client;

import java.io.InputStream;

@Service
@RequiredArgsConstructor
public class AwsS3StorageService implements StorageService {

    private final S3Client client;

    @Override
    public void upload(String bucketName, String key, InputStream inputStream) {
        // TODO: Implement AWS S3 upload logic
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
