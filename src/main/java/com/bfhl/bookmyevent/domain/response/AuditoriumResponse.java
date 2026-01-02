package com.bfhl.bookmyevent.domain.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuditoriumResponse {
    private String name;
    private UUID id;

    @JsonProperty("venue_id")
    private UUID venueId;
    private int totalSeats;
}
