package com.example.mspeymentservice.controller;

import com.example.mspeymentservice.exceptions.PaymentRecordNotFoundException;
import com.example.mspeymentservice.exceptions.ExceptionResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.example.mspeymentservice.constants.ExceptionCodes.COURIER_NOT_FOUND;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PaymentRecordNotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public ExceptionResponse exceptionHandler(PaymentRecordNotFoundException exception){
        return new ExceptionResponse(COURIER_NOT_FOUND, exception.getMessage());
    }
}
