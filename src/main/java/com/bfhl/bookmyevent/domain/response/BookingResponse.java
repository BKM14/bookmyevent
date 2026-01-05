package com.bfhl.bookmyevent.domain.response;

import com.bfhl.bookmyevent.domain.enums.BookingStatus;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Builder
@Getter
public class BookingResponse {
    private UUID id;

    @JsonProperty("user_id")
    private UUID userId;

    @JsonProperty("show_id")
    private UUID show_id;

    @JsonProperty("created_at")
    private LocalDateTime createdAt;

    private BookingStatus status;
}
