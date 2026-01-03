package com.bfhl.bookmyevent.domain.response;

import com.bfhl.bookmyevent.domain.enums.SeatCategory;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class SeatResponse {
    private UUID id;
    @JsonProperty("row_label")
    private String rowLabel;
    @JsonProperty("seat_number")
    private int seatNumber;
    @JsonProperty("seat_category")
    private SeatCategory seatCategory;
    @JsonProperty("auditorium_id")
    private UUID auditoriumId;
}
