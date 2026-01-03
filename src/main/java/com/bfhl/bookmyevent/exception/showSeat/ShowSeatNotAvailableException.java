package com.bfhl.bookmyevent.exception.showSeat;

public class ShowSeatNotAvailableException extends RuntimeException {

    public ShowSeatNotAvailableException() {
        super("Some showSeats are already booked. Please choose available ones only.");
    }

}
