package com.bfhl.bookmyevent.exception.show;

import java.util.UUID;

public class ShowBookingNotOpenException extends RuntimeException {
    public ShowBookingNotOpenException(UUID showId) {
        super("Show: " + showId + " is not open for booking yet.");
    }
}
