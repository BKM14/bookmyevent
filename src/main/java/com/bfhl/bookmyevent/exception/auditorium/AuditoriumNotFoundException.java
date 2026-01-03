package com.bfhl.bookmyevent.exception.auditorium;

import java.util.UUID;

public class AuditoriumNotFoundException extends RuntimeException {
    public AuditoriumNotFoundException(UUID uuid) {
        super("Auditorium: " + uuid + " not found.");
    }
}
