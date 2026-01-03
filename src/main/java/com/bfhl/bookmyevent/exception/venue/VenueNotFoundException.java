package com.bfhl.bookmyevent.exception.venue;

import java.util.UUID;

public class VenueNotFoundException extends RuntimeException {
    public VenueNotFoundException(UUID venueId) {
        super("Venue: " + venueId + " not found.");
    }
}
