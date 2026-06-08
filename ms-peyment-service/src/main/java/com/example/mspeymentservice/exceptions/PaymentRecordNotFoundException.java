package com.example.mspeymentservice.exceptions;

public class PaymentRecordNotFoundException extends RuntimeException {
    public PaymentRecordNotFoundException(String message) {
        super(message);
    }
}
