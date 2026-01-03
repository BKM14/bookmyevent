package com.bfhl.bookmyevent.domain.dtos.seat;

import com.bfhl.bookmyevent.domain.enums.SeatCategory;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateSeatDto {

    @NotNull(message = "Row label is required.")
    @JsonProperty("row_label")
    private String rowLabel;

    @NotNull(message = "Seat number is required.")
    @JsonProperty("seat_number")
    private int seatNumber;

    @NotNull(message = "Seat category is required.")
    @JsonProperty("seat_category")
    private SeatCategory seatCategory;

    @NotNull(message = "Auditorium Id is required.")
    @JsonProperty("auditorium_id")
    private UUID auditoriumId;

}
