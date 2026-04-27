package com.example.demo.exception;
// THIS EXCEPTION HAPPENS WHEN THERE IS DUPLICATE DATA
public class ConflictException extends AppException{
    public ConflictException(String message){
        super(message,409);
    }
}
