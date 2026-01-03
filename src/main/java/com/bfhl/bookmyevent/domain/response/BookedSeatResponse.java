package com.bfhl.bookmyevent.domain.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public class BookedSeatResponse {

    private UUID id;

    @JsonProperty("booking_id")
    private UUID bookingId;

    @JsonProperty("show_seat_id")
    private UUID showSeatId;

}
