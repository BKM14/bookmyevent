package com.bfhl.bookmyevent.domain.response;

import com.bfhl.bookmyevent.domain.enums.Genre;
import com.bfhl.bookmyevent.domain.enums.Language;
import com.bfhl.bookmyevent.domain.enums.Rating;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EventResponse {
    private UUID id;
    private String title;
    private String description;
    private Genre genre;
    private Language language;
    private Rating rating;
    private Integer durationMinutes;
}
