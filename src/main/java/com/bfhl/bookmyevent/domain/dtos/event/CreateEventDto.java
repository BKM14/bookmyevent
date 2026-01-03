package com.bfhl.bookmyevent.domain.dtos.event;

import com.bfhl.bookmyevent.domain.enums.Genre;
import com.bfhl.bookmyevent.domain.enums.Language;
import com.bfhl.bookmyevent.domain.enums.Rating;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateEventDto {

    @NotNull
    @Size(min = 2, max = 30)
    private String title;

    @Size(max = 500)
    private String description;

    @NotNull
    private Genre genre;

    @NotNull
    private Language language;

    @NotNull
    private Rating rating;

    @NotNull
    @Min(1)
    @Max(600)
    private Integer durationMinutes;

}
