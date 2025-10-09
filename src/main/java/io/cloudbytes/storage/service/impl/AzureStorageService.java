package io.cloudbytes.storage.service.impl;

import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobClient;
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
public class AzureStorageService implements StorageService {

    private final BlobContainerClient blobContainerClient;

    @Override
    public UploadResponse upload(MultipartFile file) {
        try {
            BlobClient blobClient = blobContainerClient.getBlobClient(file.getOriginalFilename());
            blobClient.upload(file.getInputStream(), file.getSize());
            
            // Get the blob URL
            String fileUrl = blobClient.getBlobUrl();

            return UploadResponse.builder()
                    .success(true)
                    .platform(Platform.AZURE.name())
                    .timestamp(System.currentTimeMillis())
                    .fileName(file.getOriginalFilename())
                    .fileUrl(fileUrl)
                    .filePath(file.getOriginalFilename())
                    .fileSize(file.getSize())
                    .contentType(file.getContentType())
                    .uploadTime(Instant.now())
                    .eTag(blobClient.getProperties().getETag())
                    .build();
        } catch (IOException e) {
            log.error("Error uploading file to Azure", e);
            throw new RuntimeException("Failed to upload file to Azure", e);
        }
    }

    @Override
    public UploadResponse upload(File file) {
        BlobClient blobClient = blobContainerClient.getBlobClient(file.getName());
        blobClient.uploadFromFile(file.getAbsolutePath());
        
        // Get the blob URL
        String fileUrl = blobClient.getBlobUrl();

        return UploadResponse.builder()
                .success(true)
                .platform(Platform.AZURE.name())
                .timestamp(System.currentTimeMillis())
                .fileName(file.getName())
                .fileUrl(fileUrl)
                .filePath(file.getName())
                .fileSize(file.length())
                .contentType("application/octet-stream")
                .uploadTime(Instant.now())
                .eTag(blobClient.getProperties().getETag())
                .build();
    }

    @Override
    public void delete(String bucketName, String key) {
        // TODO: Implement Azure delete logic
    }

    @Override
    public void update(String bucketName, String key, InputStream inputStream) {
        // TODO: Implement Azure update logic
    }

    @Override
    public Platform getPlatform() {
        return Platform.AZURE;
    }
}
