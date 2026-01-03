package com.bfhl.bookmyevent.domain.dtos.bookedSeat;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class CreateBookedSeatDto {

    @JsonProperty("booking_id")
    @NotNull(message = "Booking Id is required.")
    private UUID bookingId;

    @JsonProperty("show_seat_id")
    @NotNull(message = "ShowSeat Id is required.")
    private UUID showSeatId;

}
