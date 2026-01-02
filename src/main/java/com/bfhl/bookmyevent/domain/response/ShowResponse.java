package com.bfhl.bookmyevent.domain.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ShowResponse {
    private UUID id;

    @JsonProperty("event_id")
    private UUID eventId;

    @JsonProperty("auditorium_id")
    private UUID auditoriumId;

    @JsonProperty("start_time")
    private LocalDateTime startTime;

    @JsonProperty("end_time")
    private LocalDateTime endTime;

    @JsonProperty("booking_open")
    private boolean bookingOpen;
}
