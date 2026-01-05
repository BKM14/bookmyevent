package com.bfhl.bookmyevent.notification;

import com.bfhl.bookmyevent.domain.dtos.notification.BookingConfirmedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EmailService {

    public void simulateSend(BookingConfirmedEvent bookingConfirmedEvent) {
        if (bookingConfirmedEvent == null) {
            log.error("Received null booking confirmed event");
            return;
        }

        String email = Optional.ofNullable(bookingConfirmedEvent.getUserEmail()).orElse("unknown@example.com");
        String title = Optional.ofNullable(bookingConfirmedEvent.getEventTitle()).orElse("Unknown Event");


        log.info("Sending booking confirmation email:");
        log.info("To: {}", email);
        log.info("Subject: Booking Confirmed - {}", title);
        log.info("Event: {} at {} on {}",
                bookingConfirmedEvent.getEventTitle(),
                bookingConfirmedEvent.getVenueName(),
                bookingConfirmedEvent.getShowTime());
        log.info("Seats: {}",
                bookingConfirmedEvent.getSeats().stream()
                        .map(seat -> seat.getSeatLabel() + " (" + seat.getSeatCategory() + ")")
                        .collect(Collectors.joining(", ")));
        log.info("Booking ID: {}", bookingConfirmedEvent.getId());
    }

}
