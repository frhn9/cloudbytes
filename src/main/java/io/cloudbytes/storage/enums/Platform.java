package io.cloudbytes.storage.enums;

import io.cloudbytes.storage.exception.PlatformNotSupportedException;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

@Getter
@AllArgsConstructor
public enum Platform {
    AWS_S3("aws", "AWS S3"),
    AZURE("azure", "Azure blob storage"),
    GOOGLE_CLOUD_STORAGE("gcs","Google cloud storage");

    private final String code;
    private final String description;

    public static Platform getValue(String platform) {
        if (platform == null) {
            return null;
        }
        return Arrays.stream(Platform.values())
                .filter(platformEnum -> platformEnum.getCode().equalsIgnoreCase(platform)).findFirst()
                .orElseThrow(() -> new PlatformNotSupportedException(platform));
    }

}
