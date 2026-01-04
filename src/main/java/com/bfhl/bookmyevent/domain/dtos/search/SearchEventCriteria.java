package com.bfhl.bookmyevent.domain.dtos.search;

import com.bfhl.bookmyevent.domain.enums.Genre;
import com.bfhl.bookmyevent.domain.enums.Language;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class SearchEventCriteria {
    private String city;
    private Genre genre;
    private Language language;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
