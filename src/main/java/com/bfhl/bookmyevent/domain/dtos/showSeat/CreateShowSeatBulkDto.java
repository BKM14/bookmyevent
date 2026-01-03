package com.bfhl.bookmyevent.domain.dtos.showSeat;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class CreateShowSeatBulkDto {
    @NotEmpty(message = "At least one seat is required.")
    @JsonProperty("show_seats")
    List<CreateShowSeatDto> showSeats;

    @JsonProperty("show_id")
    @NotNull(message = "Show Id is required.")
    UUID showId;
}
