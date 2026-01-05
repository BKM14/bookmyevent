package com.bfhl.bookmyevent.notification;

import com.bfhl.bookmyevent.domain.dtos.notification.BookingConfirmedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
public class NotificationProducerService {

    private final KafkaTemplate<String, BookingConfirmedEvent> kafkaTemplate;

    public NotificationProducerService(KafkaTemplate<String, BookingConfirmedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Value("${kafka.topics.booking-confirmed:booking.confirmed}")
    private String bookingConfirmedTopic;

    public void sendBookingConfirmedEvent(BookingConfirmedEvent event) {
        try {
            validateEvent(event);

            CompletableFuture<SendResult<String, BookingConfirmedEvent>> future =
                    kafkaTemplate.send(bookingConfirmedTopic, event.getId().toString(), event);

            future.whenComplete((result, ex) -> {
                if (ex == null) {
                    log.info("Sent booking confirmed event for booking: {} to topic: {}",
                            event.getId(), bookingConfirmedTopic);
                } else {
                    log.error("Failed to send booking confirmed event for booking: {} to topic: {}",
                            event.getId(), bookingConfirmedTopic, ex);
                }
            });

        } catch (Exception e) {
            log.error("Error sending booking confirmed event for booking: {}",
                    event.getId(), e);
        }
    }

    private void validateEvent(BookingConfirmedEvent event) {
        if (event.getId() == null) {
            throw new IllegalArgumentException("Booking ID cannot be null");
        }
        if (event.getUserId() == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        if (event.getShowId() == null) {
            throw new IllegalArgumentException("Show ID cannot be null");
        }
    }
}
