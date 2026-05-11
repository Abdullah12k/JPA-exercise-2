package com.example.jpaexercise2.Api;

public class ApiException extends RuntimeException{

    public ApiException (String message){
        super(message);
    }
}