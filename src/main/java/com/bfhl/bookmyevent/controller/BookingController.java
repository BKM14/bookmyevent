package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.booking.CreateBookingDto;
import com.bfhl.bookmyevent.domain.models.User;
import com.bfhl.bookmyevent.domain.response.BookingResponse;
import com.bfhl.bookmyevent.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/bookings")
@PreAuthorize("hasRole('USER')")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(@AuthenticationPrincipal User user, @Valid @RequestBody CreateBookingDto createBookingDto) {
        BookingResponse response = bookingService.createBooking(createBookingDto, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> getBooking(@AuthenticationPrincipal User user, @PathVariable UUID id) {
        return ResponseEntity.ok(bookingService.getBooking(id, user));
    }

    @GetMapping("/my-bookings")
    public ResponseEntity<List<BookingResponse>> getUserBookings(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(bookingService.getUserBookings(user));
    }

    @PatchMapping("/{id}/confirm")
    public ResponseEntity<BookingResponse> confirmBooking(@AuthenticationPrincipal User user, @PathVariable UUID id) {
        return ResponseEntity.ok(bookingService.confirmBooking(id, user));
    }
}
