package com.example.demo.dto;

import java.time.LocalDateTime;
// data regarding the error from the response
public record ExceptionResponse(
        int status,
        LocalDateTime timeStamp,
        String message,
        String path
) {
}
