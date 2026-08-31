package com.example.transactionservice.exception;

public class CardServiceUnavailableException extends RuntimeException {

    public CardServiceUnavailableException(String message) {
        super(message);
    }
}