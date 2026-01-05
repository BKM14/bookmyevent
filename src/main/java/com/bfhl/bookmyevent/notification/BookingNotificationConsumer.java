package com.bfhl.bookmyevent.notification;

import com.bfhl.bookmyevent.domain.dtos.notification.BookingConfirmedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BookingNotificationConsumer {

    private final EmailService emailService;

    public BookingNotificationConsumer(EmailService emailService) {
        this.emailService = emailService;
    }


    @KafkaListener(
            topics = "booking.confirmed",
            groupId = "notification-service",
            errorHandler = "kafkaDefaultErrorHandler"
    )
    public void handle(BookingConfirmedEvent bookingConfirmedEvent, Acknowledgment acknowledgment) {
        try {
            emailService.simulateSend(bookingConfirmedEvent);
            acknowledgment.acknowledge();
        } catch (Exception e) {
            log.error("Error processing booking: {}", bookingConfirmedEvent.getId());
            throw e;
        }
    }

    @KafkaListener(topics = "booking.confirmed.DLT")
    public void handleFailed(BookingConfirmedEvent bookingConfirmedEvent) {
        log.error("Notification permanently failed for booking: {}", bookingConfirmedEvent.getId());
    }


}
