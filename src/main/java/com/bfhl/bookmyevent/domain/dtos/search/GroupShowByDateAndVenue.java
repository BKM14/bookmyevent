package com.bfhl.bookmyevent.domain.dtos.search;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
@Data
public class GroupShowByDateAndVenue {

    private UUID venueId;
    private LocalDateTime showDateTime;

}
