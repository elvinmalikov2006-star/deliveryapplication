package com.example.msorderservice.exception;

public class MustBePickUpFirstException extends RuntimeException{
    public MustBePickUpFirstException(String message) {
        super(message);
    }
}
