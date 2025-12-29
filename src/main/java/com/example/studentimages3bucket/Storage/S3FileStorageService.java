package com.example.studentimages3bucket.Storage;

import com.example.studentimages3bucket.Storage.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class S3FileStorageService implements FileStorageService {

    private final S3Client s3Client;

    @Value("${app.s3.bucket}")
    private String bucket;

    @Value("${app.s3.region}")
    private String region;

    @Override
    public StoredObject upload(byte[] bytes, String contentType, String originalFilename) {
        String safeName = (originalFilename == null ? "image" : originalFilename).replaceAll("\\s+", "_");
        String key = "students/" + Instant.now().toEpochMilli() + "-" + UUID.randomUUID() + "-" + safeName;

        PutObjectRequest req = PutObjectRequest.builder()
                .bucket(bucket)
                .key(key)
                .contentType(contentType == null ? "application/octet-stream" : contentType)
                .build();

        s3Client.putObject(req, RequestBody.fromBytes(bytes));

        // URL format (works if object is accessible; for private bucket we'll later do pre-signed url)
        String encodedKey = URLEncoder.encode(key, StandardCharsets.UTF_8).replace("+", "%20");
        String url = "https://" + bucket + ".s3." + region + ".amazonaws.com/" + encodedKey;

        return new StoredObject(key, url);
    }

    @Override
    public void deleteIfExists(String key) {
        if (key == null || key.isBlank()) return;
        try {
            s3Client.deleteObject(DeleteObjectRequest.builder()
                    .bucket(bucket)
                    .key(key)
                    .build());
        } catch (S3Exception ignored) {
            // keep delete idempotent
        }
    }
}
