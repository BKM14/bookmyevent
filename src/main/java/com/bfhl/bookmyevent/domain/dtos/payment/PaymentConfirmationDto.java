package com.bfhl.bookmyevent.domain.dtos.payment;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaymentConfirmationDto {

    @NotNull(message = "Booking Id is required.")
    @JsonProperty("booking_id")
    private UUID bookingId;

}
