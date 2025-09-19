package io.cloudbytes.storage.service;

import io.cloudbytes.storage.enums.Platform;

import java.io.InputStream;

public interface StorageService {
    void upload(String bucketName, String key, InputStream inputStream);
    void delete(String bucketName, String key);
    void update(String bucketName, String key, InputStream inputStream);
    Platform getPlatform();
}
