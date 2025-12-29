package com.example.studentimages3bucket.DTOs;

import jakarta.validation.constraints.NotBlank;

public record StudentUpdateRequest(
        @NotBlank(message="name is required")
        String name
) {
}
