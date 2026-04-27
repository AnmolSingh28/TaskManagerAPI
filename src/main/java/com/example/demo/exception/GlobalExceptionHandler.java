package com.example.demo.exception;


import com.example.demo.dto.ExceptionResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    //1 404
    @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ExceptionResponse> handleNotFound(ResourceNotFoundException ex, HttpServletRequest req){
            ExceptionResponse error=new ExceptionResponse(
                    404,
                    LocalDateTime.now(),
                    ex.getMessage(),
                    req.getRequestURI()
            );
            return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);

    }
    @ExceptionHandler(ConflictException.class)
        public ResponseEntity<ExceptionResponse> handleConflicts(
                ConflictException ex,
                HttpServletRequest req ){
            ExceptionResponse error=new ExceptionResponse(
                    409,
                    LocalDateTime.now(),
                    ex.getMessage(),
                    req.getRequestURI()
            );
            return new ResponseEntity<>(error,HttpStatus.CONFLICT);
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponse> handleValidation(
            MethodArgumentNotValidException ex,
            HttpServletRequest req
        ){
        String message= ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage();// konsa field fail hua aur kya msg tha ye pta chalta h
        // in binding .get(0) means pehli validation error ka mssg lelo that was defined in our main entity class or mapper class
        ExceptionResponse error=new ExceptionResponse(
                400,
                LocalDateTime.now(),
                message,
                req.getRequestURI()
        );
        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
        }

        //safety net :- agar koi exc nhi pakdi gyi toh ye pakde ga
        @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleGeneric(
            Exception ex,
            HttpServletRequest req
        )
        {
            ex.printStackTrace();
        ExceptionResponse error=new ExceptionResponse(
                500,
                LocalDateTime.now(),
                "Something went wrong",
                req.getRequestURI()

        );
        return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }


