package io.cloudbytes.storage.service.impl;

import io.cloudbytes.storage.dto.UploadResponse;
import io.cloudbytes.storage.enums.Platform;
import io.cloudbytes.storage.service.StorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class AwsS3StorageService implements StorageService {

    private final S3Client client;
    private final String bucketName;
    private final String keyPrefix;

    @Override
    public UploadResponse upload(MultipartFile file) {
        try {
            String key = keyPrefix + file.getOriginalFilename();
            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .build();
            PutObjectResponse response = client.putObject(request, RequestBody.fromInputStream(file.getInputStream(), file.getSize()));

            String fileUrl = client.utilities().getUrl(builder -> builder.bucket(bucketName).key(key)).toString();

            return UploadResponse.builder()
                    .success(true)
                    .platform(Platform.AWS_S3.name())
                    .timestamp(System.currentTimeMillis())
                    .fileName(file.getOriginalFilename())
                    .fileUrl(fileUrl)
                    .filePath(key)
                    .fileSize(file.getSize())
                    .contentType(file.getContentType())
                    .uploadTime(Instant.now())
                    .eTag(response.eTag())
                    .versionId(response.versionId())
                    .build();
        } catch (IOException e) {
            log.error("Error uploading file to AWS S3", e);
            throw new RuntimeException("Failed to upload file to AWS S3", e);
        }
    }

    @Override
    public UploadResponse upload(File file) {
        String key = keyPrefix + file.getName();
        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .build();
        PutObjectResponse response = client.putObject(request, RequestBody.fromFile(file));

        // Generate URL for the uploaded file
        String fileUrl = client.utilities().getUrl(builder -> builder.bucket(bucketName).key(key)).toString();

        return UploadResponse.builder()
                .success(true)
                .platform(Platform.AWS_S3.name())
                .timestamp(System.currentTimeMillis())
                .fileName(file.getName())
                .fileUrl(fileUrl)
                .filePath(key)
                .fileSize(file.length())
                .contentType("application/octet-stream")
                .uploadTime(Instant.now())
                .eTag(response.eTag())
                .versionId(response.versionId())
                .build();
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
