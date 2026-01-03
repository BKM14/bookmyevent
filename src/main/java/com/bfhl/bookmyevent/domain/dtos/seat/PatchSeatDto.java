package com.bfhl.bookmyevent.domain.dtos.seat;

import com.bfhl.bookmyevent.domain.enums.SeatCategory;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PatchSeatDto {

    @JsonProperty("row_label")
    private String rowLabel;

    @JsonProperty("seat_number")
    private Integer seatNumber;

    @JsonProperty("seat_category")
    private SeatCategory seatCategory;

    @JsonProperty("auditorium_id")
    private UUID auditoriumId;

}
