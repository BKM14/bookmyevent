package com.bfhl.bookmyevent.exception.booking;

import java.util.UUID;

public class BookingNotFoundException extends RuntimeException {
    public BookingNotFoundException(UUID id, UUID userId) {
        super("User: " + userId + " does not have booking: " + id);
    }
}
