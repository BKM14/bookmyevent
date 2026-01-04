package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.show.CreateShowDto;
import com.bfhl.bookmyevent.domain.dtos.show.PatchShowDto;
import com.bfhl.bookmyevent.domain.models.Show;
import com.bfhl.bookmyevent.domain.models.ShowSeat;
import com.bfhl.bookmyevent.domain.models.Venue;
import com.bfhl.bookmyevent.domain.response.ShowResponse;
import com.bfhl.bookmyevent.domain.response.ShowResponseDetails;
import com.bfhl.bookmyevent.domain.response.ShowSeatResponse;
import com.bfhl.bookmyevent.domain.response.VenueResponse;
import com.bfhl.bookmyevent.mapper.impl.show.ShowResponseMapper;
import com.bfhl.bookmyevent.service.ShowSeatService;
import com.bfhl.bookmyevent.service.ShowService;
import jakarta.validation.Valid;
import org.springframework.cache.annotation.Cacheable;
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
    private final ShowSeatService showSeatService;

    public ShowController(ShowService showService, ShowResponseMapper showResponseMapper, ShowSeatService showSeatService) {
        this.showService = showService;
        this.showResponseMapper = showResponseMapper;
        this.showSeatService = showSeatService;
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
    @Cacheable(value = "showSeats", key = "#showId", unless = "#result.isEmpty()")
    public ResponseEntity<List<ShowSeatResponse>> getShowSeatForShow(@PathVariable("showId") UUID showId) {
        List<ShowSeat> showSeatList = showSeatService.getAllSeatsForShow(showId);
        List<ShowSeatResponse> response = showSeatList.stream().map(this::showSeatToShowSeatResponse).toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{showId}/details")
    @Cacheable(value = "showDetails", key = "#showId")
    public ResponseEntity<ShowResponseDetails> getShowDetails(@PathVariable UUID showId) {
        Show show = showService.findWithVenue(showId);
        List<ShowSeatResponse> showSeatsList = showSeatService.getAllSeatsForShow(showId).stream().map(this::showSeatToShowSeatResponse).toList();
        ShowResponseDetails showResponseDetails = showToShowResponseDetails(show, show.getAuditorium().getVenue(), showSeatsList);
        return ResponseEntity.ok(showResponseDetails);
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

    public ShowResponseDetails showToShowResponseDetails(Show show, Venue venue, List<ShowSeatResponse> showSeatList) {
        return ShowResponseDetails.builder()
                .startTime(show.getStartTime())
                .endTime(show.getEndTime())
                .venue(venueToVenueResponse(venue))
                .showSeatList(showSeatList)
                .build();
    }

    public VenueResponse venueToVenueResponse(Venue venue) {
        return VenueResponse.builder()
                .id(venue.getId())
                .city(venue.getCity())
                .address(venue.getAddress())
                .name(venue.getName())
                .build();
    }

}
