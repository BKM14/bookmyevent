package com.bfhl.bookmyevent.domain.response;

import com.bfhl.bookmyevent.domain.enums.SeatCategory;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public class ShowResponseDetails {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private VenueResponse venue;
    private List<SeatCategory> seatCategories;
    private List<ShowSeatResponse> showSeatList;
}
