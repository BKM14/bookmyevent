package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.auditorium.CreateAuditoriumDto;
import com.bfhl.bookmyevent.domain.dtos.auditorium.PatchAuditoriumDto;
import com.bfhl.bookmyevent.domain.models.Auditorium;
import com.bfhl.bookmyevent.domain.response.AuditoriumResponse;
import com.bfhl.bookmyevent.domain.response.SeatResponse;
import com.bfhl.bookmyevent.mapper.impl.auditorium.AuditoriumPatchMapper;
import com.bfhl.bookmyevent.mapper.impl.auditorium.AuditoriumResponseMapper;
import com.bfhl.bookmyevent.service.AuditoriumService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/auditoriums")
@PreAuthorize("hasRole('ADMIN')")
public class AuditoriumController {

    private final AuditoriumService auditoriumService;
    private final AuditoriumResponseMapper auditoriumResponseMapper;
    private final AuditoriumPatchMapper auditoriumPatchMapper;

    public AuditoriumController(AuditoriumService auditoriumService, AuditoriumResponseMapper auditoriumResponseMapper, AuditoriumPatchMapper auditoriumPatchMapper) {
        this.auditoriumService = auditoriumService;
        this.auditoriumResponseMapper = auditoriumResponseMapper;
        this.auditoriumPatchMapper = auditoriumPatchMapper;
    }

    @PostMapping("/create")
    public ResponseEntity<AuditoriumResponse> createAuditorium(@Valid @RequestBody CreateAuditoriumDto createAuditoriumDto) {
        Auditorium response = auditoriumService.createAuditorium(createAuditoriumDto);
        AuditoriumResponse auditoriumResponse = auditoriumResponseMapper.mapToDto(response);
        return ResponseEntity.status(HttpStatus.CREATED).body(auditoriumResponse);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AuditoriumResponse> patchAuditorium(@PathVariable("id") UUID id, @RequestBody PatchAuditoriumDto patchAuditoriumDto) {
        Auditorium auditorium = auditoriumPatchMapper.mapToEntity(patchAuditoriumDto);
        Auditorium response = auditoriumService.patchAuditorium(id, auditorium);
        return ResponseEntity.ok(auditoriumResponseMapper.mapToDto(response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuditorium(@PathVariable("id") UUID id) {
        auditoriumService.deleteAuditorium(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/{id}/seats")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<SeatResponse>> getSeatsByAuditorium(@PathVariable("id") UUID auditoriumId) {
        return ResponseEntity.ok(auditoriumService.getSeatsByAuditorium(auditoriumId).stream().map(SeatController::seatToSeatResponse).toList());
    }

}
