package com.bfhl.bookmyevent.domain.dtos.showSeat;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ChangePriceDto {

    @Min(0)
    @NotNull(message = "Price is required.")
    private BigDecimal price;

}
