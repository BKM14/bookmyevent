package com.bfhl.bookmyevent.exception.showSeat;

import java.util.UUID;

public class InvalidShowSeatException extends RuntimeException {
    public InvalidShowSeatException(UUID seatId, UUID showId) {
        super("Show: " + showId + " and seat: " + seatId + " are in different auditoriums.");
    }
}
