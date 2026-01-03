package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.show.CreateShowDto;
import com.bfhl.bookmyevent.domain.dtos.show.PatchShowDto;
import com.bfhl.bookmyevent.domain.models.Show;
import com.bfhl.bookmyevent.domain.models.ShowSeat;
import com.bfhl.bookmyevent.domain.response.ShowResponse;
import com.bfhl.bookmyevent.domain.response.ShowSeatResponse;
import com.bfhl.bookmyevent.mapper.impl.show.ShowResponseMapper;
import com.bfhl.bookmyevent.repository.ShowSeatRepository;
import com.bfhl.bookmyevent.service.ShowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/shows")
@PreAuthorize("hasRole('USER')")
public class ShowController {

    private final ShowService showService;
    private final ShowResponseMapper showResponseMapper;
    private final ShowSeatRepository showSeatRepository;

    public ShowController(ShowService showService, ShowResponseMapper showResponseMapper, ShowSeatRepository showSeatRepository) {
        this.showService = showService;
        this.showResponseMapper = showResponseMapper;
        this.showSeatRepository = showSeatRepository;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ShowResponse> createShow(@Valid @RequestBody CreateShowDto createShowDto) {
        Show show = showService.createShow(createShowDto);
        ShowResponse showResponse = ShowResponse.builder()
                .bookingOpen(show.isBookingOpen())
                .endTime(show.getEndTime())
                .startTime(show.getStartTime())
                .eventId(show.getEvent().getId())
                .auditoriumId(show.getAuditorium().getId())
                .id(show.getId())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(showResponse);
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ShowResponse> patchShow(@PathVariable UUID id , @Valid @RequestBody PatchShowDto patchShowDto) {
        Show response = showService.patchShow(id, patchShowDto);
        return ResponseEntity.ok(showResponseMapper.mapToDto(response));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteShow(@PathVariable UUID id) {
        showService.deleteShow(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/{showId}/booking")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ShowResponse> setOpenBookings(@PathVariable("showId") UUID showId, @RequestParam("open") Boolean open) {
        return ResponseEntity.ok(showResponseMapper.mapToDto(showService.openOrCloseBookings(showId, open)));
    }

    @GetMapping("/{showId}/seats")
    public ResponseEntity<List<ShowSeatResponse>> getShowSeatForShow(@PathVariable("showId") UUID showId) {
        List<ShowSeat> showSeatList = showSeatRepository.findAllSeatsByShow_Id(showId);
        List<ShowSeatResponse> response = showSeatList.stream().map(this::showSeatToShowSeatResponse).toList();
        return ResponseEntity.ok(response);
    }

    public ShowSeatResponse showSeatToShowSeatResponse(ShowSeat showSeat) {
        return ShowSeatResponse.builder()
                .showId(showSeat.getShow().getId())
                .seatId(showSeat.getSeat().getId())
                .status(showSeat.getStatus())
                .price(showSeat.getPrice())
                .id(showSeat.getId())
                .build();
    }

}
