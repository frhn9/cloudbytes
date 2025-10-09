package io.cloudbytes.storage.service.impl;

import com.google.cloud.storage.Blob;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import io.cloudbytes.storage.dto.UploadResponse;
import io.cloudbytes.storage.enums.Platform;
import io.cloudbytes.storage.service.StorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class GcsStorageService implements StorageService {

    private final Storage storage;
    private final String bucketName;

    @Override
    public UploadResponse upload(MultipartFile file) {
        try {
            BlobId blobId = BlobId.of(this.bucketName, file.getOriginalFilename());
            BlobInfo blobInfo = BlobInfo.newBuilder(blobId)
                    .setContentType(file.getContentType())
                    .build();

            Blob blob = storage.create(blobInfo, file.getBytes());

            // Generate URL for the uploaded file
            String fileUrl = String.format("https://storage.googleapis.com/%s/%s",
                    this.bucketName, file.getOriginalFilename());

            return UploadResponse.builder()
                    .success(true)
                    .platform(Platform.GOOGLE_CLOUD_STORAGE.name())
                    .timestamp(System.currentTimeMillis())
                    .fileName(file.getOriginalFilename())
                    .fileUrl(fileUrl)
                    .filePath(file.getOriginalFilename())
                    .fileSize(file.getSize())
                    .contentType(file.getContentType())
                    .uploadTime(Instant.now())
                    .eTag(blob.getEtag())
                    .build();
        } catch (IOException e) {
            log.error("Error uploading file to GCS", e);
            throw new RuntimeException("Failed to upload file to GCS", e);
        }
    }

    @Override
    public UploadResponse upload(File file) {
        try {
            BlobId blobId = BlobId.of(this.bucketName, file.getName());
            BlobInfo blobInfo = BlobInfo.newBuilder(blobId)
                    .setContentType("application/octet-stream")
                    .build();

            Blob blob = storage.create(blobInfo, new java.io.FileInputStream(file));

            // Generate URL for the uploaded file
            String fileUrl = String.format("https://storage.googleapis.com/%s/%s",
                    this.bucketName, file.getName());

            return UploadResponse.builder()
                    .success(true)
                    .platform(Platform.GOOGLE_CLOUD_STORAGE.name())
                    .timestamp(System.currentTimeMillis())
                    .fileName(file.getName())
                    .fileUrl(fileUrl)
                    .filePath(file.getName())
                    .fileSize(file.length())
                    .contentType("application/octet-stream")
                    .uploadTime(Instant.now())
                    .eTag(blob.getEtag())
                    .build();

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
