package com.bfhl.bookmyevent.exception;

import java.time.Instant;

public class ApiError {

    private final String message;
    private final int status;
    private final Instant timestamp = Instant.now();

    public ApiError(String message, int status) {
        this.message = message;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
