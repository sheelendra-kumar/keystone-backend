package com.zidio.exception;

public class InvalidWorkOrderStatusException extends RuntimeException {
    public InvalidWorkOrderStatusException(String message) {
        super(message);
    }
}