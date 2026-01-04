package com.bfhl.bookmyevent.domain.dtos.search;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
@Data
public class SearchShowByVenueAndTimeDto {
    @JsonProperty("venue_id")
    private UUID venueId;

    @JsonProperty("start_time")
    private LocalDateTime startTime;

    @JsonProperty("end_time")
    private LocalDateTime endTime;
}
