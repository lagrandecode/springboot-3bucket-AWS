package com.example.studentimages3bucket.Storage;

public interface FileStorageService {

    record StoredObject(String key, String url){}
    StoredObject upload(byte[] bytes, String contentType, String originalFilename);
    void deleteIfExists(String key);
}
