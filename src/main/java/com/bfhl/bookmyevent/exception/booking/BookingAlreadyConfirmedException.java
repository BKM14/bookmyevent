package com.bfhl.bookmyevent.exception.booking;

import java.util.UUID;

public class BookingAlreadyConfirmedException extends RuntimeException {
    public BookingAlreadyConfirmedException(UUID id, UUID userId) {
        super("Booking: " + id + " by User: " + userId + " has already been confirmed.");
    }
}
