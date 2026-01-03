package com.bfhl.bookmyevent.exception.seat;

import java.util.UUID;

public class SeatConflictException extends RuntimeException {
    public SeatConflictException(UUID auditoriumId, String rowLabel, Integer seatNumber) {
        super("The seat: " + rowLabel + seatNumber + " at Auditorium: " + auditoriumId + " already exists.");
    }
}
