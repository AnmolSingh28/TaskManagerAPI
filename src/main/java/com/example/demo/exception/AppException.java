package com.example.demo.exception;

//BASE CLASS FOR EXCEPTION HANDLING
public class AppException extends RuntimeException{
    private final int statusCode; //every exc will have its own status code

    public AppException(String message,int statusCode){ //pass only string tu runtimeexception as parent class runtime can only accept string
        super(message);// gives this error to parent class RuntimeException
        this.statusCode=statusCode;
    }
    public int getStatusCode(){
        return statusCode;
    }

}
