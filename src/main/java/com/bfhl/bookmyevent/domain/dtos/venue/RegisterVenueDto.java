package com.bfhl.bookmyevent.domain.dtos.venue;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RegisterVenueDto {

    @Size(min = 3, max = 20)
    @NotBlank(message = "name is required.")
    private String name;

    @Size(min = 3, max = 20)
    @NotBlank(message = "city is required.")
    private String city;

    @Size(min = 3, max = 50)
    @NotBlank(message = "address is required")
    private String address;

}
