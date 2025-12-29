package com.example.studentimages3bucket.Service;


import com.example.studentimages3bucket.DTOs.StudentRequest;
import com.example.studentimages3bucket.DTOs.StudentResponse;
import com.example.studentimages3bucket.DTOs.StudentUpdateRequest;
import com.example.studentimages3bucket.Entity.Student;
import com.example.studentimages3bucket.Exceptions.NotFoundException;
import com.example.studentimages3bucket.Repository.StudentRepository;
import com.example.studentimages3bucket.Storage.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{

    private final StudentRepository studentRepository;
    private final FileStorageService fileStorageService;
    @Override
    public StudentResponse create(StudentRequest studentRequest, MultipartFile image) {
        Student s = Student.builder()
                .name(studentRequest.name())
                .build();
        if (image != null && !image.isEmpty()){
            uploadAttachedImage(s,image);
        }
        Student saved =  studentRepository.save(s);
        return new StudentResponse(saved.getId(),saved.getName(),saved.getImageUrl());
    }

    private void uploadAttachedImage(Student s, MultipartFile image) {
        try {
            byte[] bytes = image.getBytes();
            String contentType = image.getContentType();
            String originalFilename = image.getOriginalFilename();
            var stored = fileStorageService.upload(bytes,contentType,originalFilename);
            s.setImageKey(stored.key());
            s.setImageUrl(stored.url());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public StudentResponse getById(UUID id) {
        Student s = studentRepository.findById(id)
                .orElseThrow(()->new NotFoundException("Student not found"+id));
        return new StudentResponse(s.getId(),s.getName(),s.getImageUrl());
    }

    @Override
    public List<StudentResponse> getAll() {
        return studentRepository.findAll()
                .stream()
                .map(s -> new StudentResponse(s.getId(),s.getName(),s.getImageUrl()))
                .toList();
    }

    @Override
    public StudentResponse update(UUID id, StudentUpdateRequest studentRequest, MultipartFile image) {
        Student s = studentRepository.findById(id)
                .orElseThrow(()->new NotFoundException("Student not found"+id));
        s.setName(studentRequest.name());


        if(image != null && !image.isEmpty()){
            fileStorageService.deleteIfExists(s.getImageKey());
            uploadAttachedImage(s,image);
        }

        Student saved = studentRepository.save(s);
        return new StudentResponse(saved.getId(),saved.getName(),saved.getImageUrl());
    }

    @Override
    public void delete(UUID id) {
        Student s = studentRepository.findById(id)
                .orElseThrow(()->new NotFoundException("Student not found"+id));
        studentRepository.delete(s);

    }
}
