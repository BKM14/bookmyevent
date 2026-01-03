package com.bfhl.bookmyevent.exception.seat;

import java.util.UUID;

public class SeatNotFoundException extends RuntimeException{
    public SeatNotFoundException(UUID seatId) {
        super("Seat: " + seatId + " not found.");
    }
}
