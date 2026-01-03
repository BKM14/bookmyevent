package com.bfhl.bookmyevent.domain.dtos.venue;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PatchVenueDto {

    @Size(min = 3, max = 20)
    private String name;

    @Size(min = 3, max = 20)
    private String city;

    @Size(min = 3, max = 50)
    private String address;

}
