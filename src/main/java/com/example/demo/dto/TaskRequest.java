package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequest(
    @NotBlank(message="Please write the title below")
    @Size(min=4,message = "The title length should be more")
        String title,
    @Size(min=4,max=150)
        String description,
    @Size(min=2,max=12)
        String status
) {
}
