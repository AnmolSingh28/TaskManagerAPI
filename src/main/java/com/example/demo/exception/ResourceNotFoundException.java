package com.example.demo.exception;

// A type of EXCEPTION
public class ResourceNotFoundException extends AppException {
    public ResourceNotFoundException(String resourceName,Long id){
        super(resourceName+"with id number:"+id,404);
    }
}
