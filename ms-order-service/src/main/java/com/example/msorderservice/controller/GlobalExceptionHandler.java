package com.example.msorderservice.controller;

import com.example.msorderservice.exception.*;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.example.msorderservice.constants.ExceptionCodes.*;
import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoAvailableCourierException.class)
    @ResponseStatus(CONFLICT)
    public ExceptionResponse exceptionHande(NoAvailableCourierException exception){
        return new ExceptionResponse(NO_AVAILABLE_COURIER, exception.getMessage());
    }

    @ExceptionHandler(OrderNotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public ExceptionResponse exceptionHande(OrderNotFoundException exception){
        return new ExceptionResponse(ORDER_NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(NotBePickUpException.class)
    @ResponseStatus(NOT_FOUND)
    public ExceptionResponse exceptionHande(NotBePickUpException exception){
        return new ExceptionResponse(ORDER_CAN_NOT_BE_PICK_UP, exception.getMessage());
    }

    @ExceptionHandler(MustBePickUpFirstException.class)
    @ResponseStatus(NOT_FOUND)
    public ExceptionResponse exceptionHande(MustBePickUpFirstException exception){
        return new ExceptionResponse(ORDER_MUST_BE_PICK_UP_FIRST, exception.getMessage());
    }
}
