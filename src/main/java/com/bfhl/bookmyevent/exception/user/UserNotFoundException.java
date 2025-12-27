package com.bfhl.bookmyevent.exception.user;

import java.util.UUID;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(UUID userId) {
        super("User with id: " + userId + " not found.");
    }
}
