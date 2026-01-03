package com.bfhl.bookmyevent.exception.show;

import java.time.LocalDateTime;
import java.util.UUID;

public class ShowTimeConflictException extends RuntimeException {
    public ShowTimeConflictException(UUID auditoriumId, LocalDateTime startTime, LocalDateTime endTime) {
        super("Show already exists for " + auditoriumId + " from " + startTime + " to " + endTime);
    }
}
