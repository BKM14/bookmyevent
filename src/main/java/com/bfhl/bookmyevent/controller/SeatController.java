package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.seat.CreateSeatDto;
import com.bfhl.bookmyevent.domain.dtos.seat.PatchSeatDto;
import com.bfhl.bookmyevent.domain.models.Auditorium;
import com.bfhl.bookmyevent.domain.models.Seat;
import com.bfhl.bookmyevent.domain.response.SeatResponse;
import com.bfhl.bookmyevent.service.SeatService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/seats")
@PreAuthorize("hasRole('USER')")
public class SeatController {

    private final SeatService seatService;


    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SeatResponse> createSeat(@Valid @RequestBody CreateSeatDto createSeatDto) {
        Seat savedSeat = seatService.createSeat(createSeatDtoToSeat(createSeatDto));
        return ResponseEntity.status(HttpStatus.CREATED).body(seatToSeatResponse(savedSeat));
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SeatResponse> patchSeat(@PathVariable("id") UUID id, @Valid @RequestBody PatchSeatDto patchSeatDto) {
        Seat seat = patchSeatDtoToSeat(patchSeatDto);
        Seat patchedSeat = seatService.patchSeat(id, seat);
        return ResponseEntity.ok(seatToSeatResponse(patchedSeat));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteSeat(@PathVariable("id") UUID id) {
        seatService.deleteSeat(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SeatResponse> getSeat(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(seatToSeatResponse(seatService.getSeatOrThrow(id)));
    }

    private Seat createSeatDtoToSeat(CreateSeatDto createSeatDto) {
        Auditorium auditorium = Auditorium.builder().id(createSeatDto.getAuditoriumId()).build();


        return Seat.builder()
                .seatNumber(createSeatDto.getSeatNumber())
                .seatCategory(createSeatDto.getSeatCategory())
                .auditorium(auditorium)
                .rowLabel(createSeatDto.getRowLabel())
                .build();
    }

    private Seat patchSeatDtoToSeat(PatchSeatDto patchSeatDto) {
        return Seat.builder()
                .seatNumber(patchSeatDto.getSeatNumber())
                .rowLabel(patchSeatDto.getRowLabel())
                .auditorium(patchSeatDto.getAuditoriumId() != null ?
                        Auditorium.builder().id(patchSeatDto.getAuditoriumId()).build()
                        : null
                )
                .seatCategory(patchSeatDto.getSeatCategory())
                .build();
    }

    public static SeatResponse seatToSeatResponse(Seat seat) {
        return SeatResponse.builder()
                .seatNumber(seat.getSeatNumber())
                .seatCategory(seat.getSeatCategory())
                .id(seat.getId())
                .auditoriumId(seat.getAuditorium().getId())
                .rowLabel(seat.getRowLabel())
                .build();
    }
}
