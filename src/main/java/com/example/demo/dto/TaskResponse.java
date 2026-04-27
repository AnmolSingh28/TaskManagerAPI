package com.example.demo.dto;

import java.time.LocalDateTime;

public record TaskResponse(
        Long id,
        String title,
        String description,
        String status,
        LocalDateTime createdAt
) {
}
