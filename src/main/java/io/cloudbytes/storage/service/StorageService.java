package io.cloudbytes.storage.service;

import io.cloudbytes.storage.enums.Platform;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.InputStream;

public interface StorageService {

    void upload(MultipartFile file);

    void upload(File file);

    void delete(String bucketName, String key);

    void update(String bucketName, String key, InputStream inputStream);

    Platform getPlatform();

}
