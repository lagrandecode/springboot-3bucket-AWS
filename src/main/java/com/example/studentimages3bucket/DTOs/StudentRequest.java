package com.example.studentimages3bucket.DTOs;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record StudentRequest(
//        @NotBlank(message = "name is required")
        String name
) {
}
