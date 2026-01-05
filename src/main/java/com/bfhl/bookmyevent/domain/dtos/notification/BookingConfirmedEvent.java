package com.bfhl.bookmyevent.domain.dtos.notification;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingConfirmedEvent {
    private UUID id;
    private UUID userId;
    private String userEmail;
    private String userPhone;
    private UUID showId;
    private String eventTitle;
    private String venueName;
    private LocalDateTime showTime;
    private List<BookedSeatInfo> seats;
    private LocalDateTime bookingTime;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BookedSeatInfo {
        private String seatLabel;
        private String seatCategory;
        private BigDecimal price;
    }
}