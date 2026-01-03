package com.bfhl.bookmyevent.domain.dtos.show;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PatchShowDto {

    @JsonProperty("event_id")
    private UUID eventId;

    @JsonProperty("auditorium_id")
    private UUID auditoriumId;

    @JsonProperty("start_time")
    private LocalDateTime startTime;

    @JsonProperty("booking_open")
    private Boolean bookingOpen;

}
