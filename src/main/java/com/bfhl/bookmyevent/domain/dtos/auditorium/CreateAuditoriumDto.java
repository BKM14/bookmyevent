package com.bfhl.bookmyevent.domain.dtos.auditorium;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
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
public class CreateAuditoriumDto {

    @NotBlank(message = "Auditorium name is required.")
    private String name;

    @NotNull
    private int totalSeats;

    @NotNull(message = "Venue id is required.")
    @JsonProperty("venue_id")
    private UUID venueId;

}
