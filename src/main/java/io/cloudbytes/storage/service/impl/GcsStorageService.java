package io.cloudbytes.storage.service.impl;

import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import io.cloudbytes.storage.config.GcsStorageProperties;
import io.cloudbytes.storage.enums.Platform;
import io.cloudbytes.storage.service.StorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

@Slf4j
@Service
@RequiredArgsConstructor
public class GcsStorageService implements StorageService {

    private final Storage storage;
    private final String bucketName;

    @Override
    public void upload(MultipartFile file) {
        try {
            BlobId blobId = BlobId.of(this.bucketName, file.getOriginalFilename());
            BlobInfo blobInfo = BlobInfo.newBuilder(blobId).build();
            try (InputStream inputStream = file.getInputStream()) {
                storage.create(blobInfo, inputStream);
            }
            log.info("File uploaded successfully to GCS bucket: {}, filename: {}", this.bucketName, file.getOriginalFilename());
        } catch (IOException e) {
            log.error("Error uploading file to GCS", e);
            throw new RuntimeException("Failed to upload file to GCS", e);
        }
    }

    @Override
    public void upload(File file) {
        try {
            BlobId blobId = BlobId.of(this.bucketName, file.getName());
            BlobInfo blobInfo = BlobInfo.newBuilder(blobId).build();
            try (java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file)) {
                storage.create(blobInfo, fileInputStream);
            }
            log.info("File uploaded successfully to GCS bucket: {}, filename: {}", this.bucketName, file.getName());
        } catch (IOException e) {
            log.error("Error uploading file to GCS", e);
            throw new RuntimeException("Failed to upload file to GCS", e);
        }
    }

    @Override
    public void delete(String bucketName, String key) {
        // TODO: Implement GCS delete logic
    }

    @Override
    public void update(String bucketName, String key, InputStream inputStream) {
        // TODO: Implement GCS update logic
    }

    @Override
    public Platform getPlatform() {
        return Platform.GOOGLE_CLOUD_STORAGE;
    }
}
