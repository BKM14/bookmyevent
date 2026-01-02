package com.bfhl.bookmyevent.exception.user;

import java.util.UUID;

public class AuditoriumNotFoundException extends RuntimeException {
    public AuditoriumNotFoundException(UUID uuid) {
        super("Auditorium: " + uuid + " not found.");
    }
}
