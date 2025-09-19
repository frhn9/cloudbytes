package io.cloudbytes.storage.service.impl;

import com.azure.storage.blob.BlobContainerClient;
import io.cloudbytes.storage.enums.Platform;
import io.cloudbytes.storage.service.StorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
@RequiredArgsConstructor
public class AzureStorageService implements StorageService {

    private final BlobContainerClient blobContainerClient;

    @Override
    public void upload(String bucketName, String key, InputStream inputStream) {
        // TODO: Implement Azure upload logic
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
