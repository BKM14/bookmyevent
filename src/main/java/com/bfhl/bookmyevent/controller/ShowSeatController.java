package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.showSeat.ChangePriceDto;
import com.bfhl.bookmyevent.domain.dtos.showSeat.CreateShowSeatBulkDto;
import com.bfhl.bookmyevent.domain.response.ShowSeatResponse;
import com.bfhl.bookmyevent.service.ShowSeatService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/show-seats")
@PreAuthorize("hasRole('ADMIN')")
public class ShowSeatController {

    private final ShowSeatService showSeatService;

    public ShowSeatController(ShowSeatService showSeatService) {
        this.showSeatService = showSeatService;
    }

    @PostMapping
    public ResponseEntity<List<ShowSeatResponse>> createShowSeatsInBulk(@Valid @RequestBody CreateShowSeatBulkDto createShowSeatBulkDto) {
        List<ShowSeatResponse> response = showSeatService.bulkCreateSeatsForShow(createShowSeatBulkDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ShowSeatResponse> changeShowSeatPrice(@PathVariable UUID id, @Valid @RequestBody ChangePriceDto changePriceDto) {
        ShowSeatResponse newShowSeat = showSeatService.changeShowSeatPrice(id, changePriceDto.getPrice());
        return ResponseEntity.ok(newShowSeat);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShowSeat(@PathVariable UUID id) {
        showSeatService.deleteShowSeat(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShowSeatResponse> getShowSeat(@PathVariable UUID id) {
        return ResponseEntity.ok(showSeatService.getShowSeatResponseOrThrow(id));
    }

}
