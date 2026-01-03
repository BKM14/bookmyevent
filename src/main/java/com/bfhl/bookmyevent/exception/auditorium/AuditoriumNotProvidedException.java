package com.bfhl.bookmyevent.exception.auditorium;

public class AuditoriumNotProvidedException extends RuntimeException {
    public AuditoriumNotProvidedException() {
        super("Auditorium must be provided.");
    }
}
