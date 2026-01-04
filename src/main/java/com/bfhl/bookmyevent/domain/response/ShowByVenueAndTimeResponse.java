package com.bfhl.bookmyevent.domain.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
@Getter
@Setter
public class ShowByVenueAndTimeResponse {

    private UUID id;

    private UUID eventId;

    private UUID auditoriumId;

    private UUID venueId;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private boolean bookingOpen = false;

}
