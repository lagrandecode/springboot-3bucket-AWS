package com.example.studentimages3bucket.DTOs;

import java.util.UUID;

public record StudentResponse(
        UUID id,
        String name,
        String imageUrl
) {
}
