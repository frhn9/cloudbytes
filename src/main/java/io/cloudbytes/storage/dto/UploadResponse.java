package io.cloudbytes.storage.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UploadResponse {

    private boolean success;

    private String platform;

    private long timestamp;

    private String fileName;

    private String fileUrl;

    private String filePath;

    private long fileSize;

    private String contentType;

    private Instant uploadTime;

    private String eTag;

    private String versionId;

}