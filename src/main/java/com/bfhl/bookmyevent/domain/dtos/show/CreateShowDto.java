package com.bfhl.bookmyevent.domain.dtos.show;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CreateShowDto {

    @JsonProperty("event_id")
    @NotNull(message = "Event Id is required.")
    private UUID eventId;

    @JsonProperty("auditorium_id")
    @NotNull(message = "Auditorium Id is required.")
    private UUID auditoriumId;

    @NotNull(message = "Start time is required.")
    @JsonProperty("start_time")
    private LocalDateTime startTime;

    @NotNull(message = "BookingOpen is required.")
    @JsonProperty("booking_open")
    private boolean bookingOpen;

}
