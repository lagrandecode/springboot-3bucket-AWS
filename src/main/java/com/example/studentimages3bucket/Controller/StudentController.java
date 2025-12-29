package com.example.studentimages3bucket.Controller;


import com.example.studentimages3bucket.DTOs.StudentRequest;
import com.example.studentimages3bucket.DTOs.StudentResponse;
import com.example.studentimages3bucket.DTOs.StudentUpdateRequest;
import com.example.studentimages3bucket.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public StudentResponse create(@RequestPart("student") @Valid StudentRequest studentRequest,
                                  @RequestPart(value = "image", required = false)MultipartFile image) {
        return studentService.create(studentRequest,image);
    }

    @GetMapping("/{id}")
    public StudentResponse getById(@PathVariable UUID id) {
        return studentService.getById(id);
    }

    @GetMapping
    public List<StudentResponse> getAll() {
        return studentService.getAll();
    }

    @PutMapping(value = "{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public StudentResponse update(@PathVariable UUID id, @RequestBody @Valid StudentUpdateRequest studentRequest,
                                  @RequestPart(value = "image",required = false)MultipartFile image) {
        return studentService.update(id, studentRequest,image);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        studentService.delete(id);
    }
}
