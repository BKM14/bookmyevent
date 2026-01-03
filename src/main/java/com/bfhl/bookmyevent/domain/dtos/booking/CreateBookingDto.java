package com.bfhl.bookmyevent.domain.dtos.booking;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.util.List;
import java.util.UUID;

@Getter
public class CreateBookingDto {

    @JsonProperty("show_id")
    @NotNull(message = "Show Id is required.")
    private UUID showId;

    @JsonProperty("show_seat_ids")
    @NotEmpty(message = "At least one seat must be selected.")
    private List<UUID> showSeatIds;

}
