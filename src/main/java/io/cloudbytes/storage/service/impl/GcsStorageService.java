package io.cloudbytes.storage.service.impl;

import com.google.cloud.storage.Storage;
import io.cloudbytes.storage.enums.Platform;
import io.cloudbytes.storage.service.StorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
@RequiredArgsConstructor
public class GcsStorageService implements StorageService {

    private final Storage storage;

    @Override
    public void upload(String bucketName, String key, InputStream inputStream) {
        // TODO: Implement GCS upload logic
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
