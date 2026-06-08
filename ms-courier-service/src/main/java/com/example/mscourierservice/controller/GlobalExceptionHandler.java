package com.example.mscourierservice.controller;

import com.example.mscourierservice.exception.CourierNotFoundException;
import com.example.mscourierservice.exception.ExceptionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.example.mscourierservice.constants.ExceptionCodes.COURIER_NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CourierNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionResponse handleException(CourierNotFoundException exception){
        return new ExceptionResponse(COURIER_NOT_FOUND, exception.getMessage());
    }
}
