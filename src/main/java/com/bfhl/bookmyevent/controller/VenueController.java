package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.PatchVenueDto;
import com.bfhl.bookmyevent.domain.dtos.RegisterVenueDto;
import com.bfhl.bookmyevent.domain.dtos.VenueResponseDto;
import com.bfhl.bookmyevent.domain.models.Venue;
import com.bfhl.bookmyevent.mapper.impl.VenueCreateMapper;
import com.bfhl.bookmyevent.mapper.impl.VenuePatchMapper;
import com.bfhl.bookmyevent.mapper.impl.VenueResponseMapper;
import com.bfhl.bookmyevent.service.VenueService;
import com.bfhl.bookmyevent.util.StringToUuid;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/venues")
@PreAuthorize("hasRole('USER')")
public class VenueController {

    private final VenueService venueService;
    private final VenueCreateMapper venueCreateMapper;
    private final VenueResponseMapper venueResponseMapper;
    private final VenuePatchMapper venuePatchMapper;


    public VenueController(VenueService venueService, VenueCreateMapper venueCreateMapper, VenueResponseMapper venueResponseMapper, VenuePatchMapper venuePatchMapper) {
        this.venueService = venueService;
        this.venueCreateMapper = venueCreateMapper;
        this.venueResponseMapper = venueResponseMapper;
        this.venuePatchMapper = venuePatchMapper;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/register")
    public ResponseEntity<VenueResponseDto> registerVenue(@Valid @RequestBody RegisterVenueDto registerVenueDto) {
        Venue venue =  venueCreateMapper.mapToEntity(registerVenueDto);
        Venue response = venueService.createVenue(venue);
        return ResponseEntity.status(HttpStatus.CREATED).body(venueResponseMapper.mapToDto(response));
    }

    @GetMapping
    public ResponseEntity<Page<VenueResponseDto>> paginatedVenues(Pageable pageable) {
        Page<VenueResponseDto> venues = venueService.listPaginatedVenues(pageable).map(venueResponseMapper::mapToDto);
        return ResponseEntity.status(HttpStatus.OK).body(venues);
    }

    @DeleteMapping(path = "/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteVenue(@PathVariable("id") String id) {
        UUID uuid = StringToUuid.convertToUuidOrThrow(id);
        venueService.deleteVenue(uuid);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping(path = "/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<VenueResponseDto> patchVenue(@Valid @RequestBody PatchVenueDto patchVenueDto, @PathVariable("id") String id) {
        UUID uuid = StringToUuid.convertToUuidOrThrow(id);
        Venue response = venueService.patchVenue(uuid, venuePatchMapper.mapToEntity(patchVenueDto));
        return ResponseEntity.status(HttpStatus.OK).body(venueResponseMapper.mapToDto(response));
    }

}
