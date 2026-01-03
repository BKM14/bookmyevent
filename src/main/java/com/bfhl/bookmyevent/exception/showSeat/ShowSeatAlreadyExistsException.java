package com.bfhl.bookmyevent.exception.showSeat;

import java.util.UUID;

public class ShowSeatAlreadyExistsException extends RuntimeException {
    public ShowSeatAlreadyExistsException(UUID showId, UUID seatId) {
        super("Seat: " + seatId + " already exists for Show: " + showId);
    }
}
