package com.bfhl.bookmyevent.domain.dtos.search;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class SearchVenuesByCity {

    @NotNull(message = "City is required.")
    private String city;

    private String name;

}
