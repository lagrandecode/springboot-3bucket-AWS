package com.example.studentimages3bucket.Service;

import com.example.studentimages3bucket.DTOs.StudentRequest;
import com.example.studentimages3bucket.DTOs.StudentResponse;
import com.example.studentimages3bucket.DTOs.StudentUpdateRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

public interface StudentService {
    StudentResponse create(StudentRequest studentRequest, MultipartFile file);
    StudentResponse getById(UUID id);
    List<StudentResponse> getAll();
    StudentResponse update(UUID id, StudentUpdateRequest studentRequest, MultipartFile file);
    void delete(UUID id);
}
