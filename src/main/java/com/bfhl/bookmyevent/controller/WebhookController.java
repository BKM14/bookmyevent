package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.payment.PaymentConfirmationDto;
import com.bfhl.bookmyevent.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/webhooks")
public class WebhookController {

    private final BookingService bookingService;

    public WebhookController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/payment-confirmation")
    @PreAuthorize("hasRole('BANK')")
    public ResponseEntity<Void> handlePaymentConfirmation(@RequestBody PaymentConfirmationDto confirmation) {
        bookingService.confirmBookingViaWebhook(confirmation.getBookingId());
        return ResponseEntity.ok().build();
    }
}
