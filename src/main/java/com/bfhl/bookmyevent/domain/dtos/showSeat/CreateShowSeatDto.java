package com.bfhl.bookmyevent.domain.dtos.showSeat;

import com.bfhl.bookmyevent.domain.enums.SeatStatus;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CreateShowSeatDto {
    @JsonProperty("seat_id")
    @NotNull(message = "SeatId is required.")
    private UUID seatId;

    @NotNull(message = "Status is required.")
    private SeatStatus status;

    @NotNull(message = "Price is required.")
    private BigDecimal price;
}
