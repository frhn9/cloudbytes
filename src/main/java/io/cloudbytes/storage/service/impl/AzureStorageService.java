package io.cloudbytes.storage.service.impl;

import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobClient;
import com.azure.storage.blob.BlobServiceClient;
import io.cloudbytes.storage.enums.Platform;
import io.cloudbytes.storage.service.StorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

@Slf4j
@Service
@RequiredArgsConstructor
public class AzureStorageService implements StorageService {

    private final BlobContainerClient blobContainerClient;

    @Override
    public void upload(MultipartFile file) {
        try {
            BlobClient blobClient = blobContainerClient.getBlobClient(file.getOriginalFilename());
            blobClient.upload(file.getInputStream(), file.getSize());
            log.info("File uploaded successfully to Azure blob: {}", file.getOriginalFilename());
        } catch (IOException e) {
            log.error("Error uploading file to Azure", e);
            throw new RuntimeException("Failed to upload file to Azure", e);
        }
    }

    @Override
    public void upload(File file) {
        BlobClient blobClient = blobContainerClient.getBlobClient(file.getName());
        blobClient.uploadFromFile(file.getAbsolutePath());
        log.info("File uploaded successfully to Azure blob: {}", file.getName());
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
