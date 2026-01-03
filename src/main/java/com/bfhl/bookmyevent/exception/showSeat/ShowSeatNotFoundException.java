package com.bfhl.bookmyevent.exception.showSeat;

import java.util.UUID;

public class ShowSeatNotFoundException extends RuntimeException {
    public ShowSeatNotFoundException(UUID showSeatId) {
        super("ShowSeat: " + showSeatId + " not found.");
    }
}
