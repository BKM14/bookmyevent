package com.bfhl.bookmyevent.exception;

public class InvalidUuidException extends RuntimeException {
    public InvalidUuidException() {
        super("Invalid UUID.");
    }
}
