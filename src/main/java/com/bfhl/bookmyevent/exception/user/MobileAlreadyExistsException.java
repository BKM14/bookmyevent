package com.bfhl.bookmyevent.exception.user;

public class MobileAlreadyExistsException extends RuntimeException {
    public MobileAlreadyExistsException(String mobile) {
        super("Mobile: " + mobile + " already exists.");
    }
}
