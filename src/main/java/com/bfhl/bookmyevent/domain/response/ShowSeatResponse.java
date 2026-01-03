package com.bfhl.bookmyevent.domain.response;

import com.bfhl.bookmyevent.domain.enums.SeatStatus;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class ShowSeatResponse {

    private UUID id;

    @JsonProperty("show_id")
    private UUID showId;

    @JsonProperty("seat_id")
    private UUID seatId;

    private SeatStatus status;

    private BigDecimal price;
}
