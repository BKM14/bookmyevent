package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.venue.PatchVenueDto;
import com.bfhl.bookmyevent.domain.dtos.venue.RegisterVenueDto;
import com.bfhl.bookmyevent.domain.response.AuditoriumResponse;
import com.bfhl.bookmyevent.domain.response.VenueResponse;
import com.bfhl.bookmyevent.domain.models.Venue;
import com.bfhl.bookmyevent.mapper.impl.auditorium.AuditoriumResponseMapper;
import com.bfhl.bookmyevent.mapper.impl.venue.VenueCreateMapper;
import com.bfhl.bookmyevent.mapper.impl.venue.VenuePatchMapper;
import com.bfhl.bookmyevent.mapper.impl.venue.VenueResponseMapper;
import com.bfhl.bookmyevent.service.AuditoriumService;
import com.bfhl.bookmyevent.service.VenueService;
import com.bfhl.bookmyevent.util.StringToUuid;
import jakarta.validation.Valid;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/venues")
@PreAuthorize("hasRole('USER')")
public class VenueController {

    private final VenueService venueService;
    private final VenueCreateMapper venueCreateMapper;
    private final VenueResponseMapper venueResponseMapper;
    private final VenuePatchMapper venuePatchMapper;
    private final AuditoriumResponseMapper auditoriumResponseMapper;
    private final AuditoriumService auditoriumService;


    public VenueController(VenueService venueService, VenueCreateMapper venueCreateMapper, VenueResponseMapper venueResponseMapper, VenuePatchMapper venuePatchMapper, AuditoriumResponseMapper auditoriumResponseMapper, AuditoriumService auditoriumService) {
        this.venueService = venueService;
        this.venueCreateMapper = venueCreateMapper;
        this.venueResponseMapper = venueResponseMapper;
        this.venuePatchMapper = venuePatchMapper;
        this.auditoriumResponseMapper = auditoriumResponseMapper;
        this.auditoriumService = auditoriumService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/register")
    public ResponseEntity<VenueResponse> registerVenue(@Valid @RequestBody RegisterVenueDto registerVenueDto) {
        Venue venue =  venueCreateMapper.mapToEntity(registerVenueDto);
        Venue response = venueService.createVenue(venue);
        return ResponseEntity.status(HttpStatus.CREATED).body(venueResponseMapper.mapToDto(response));
    }

    @GetMapping
    @Cacheable(value = "venues", key = "'all_page_' + #pageable.pageNumber + '_' + #pageable.pageSize")
    public ResponseEntity<Page<VenueResponse>> paginatedVenues(Pageable pageable) {
        Page<VenueResponse> venues = venueService.listPaginatedVenues(pageable).map(venueResponseMapper::mapToDto);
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
    public ResponseEntity<VenueResponse> patchVenue(@Valid @RequestBody PatchVenueDto patchVenueDto, @PathVariable("id") String id) {
        UUID uuid = StringToUuid.convertToUuidOrThrow(id);
        Venue response = venueService.patchVenue(uuid, venuePatchMapper.mapToEntity(patchVenueDto));
        return ResponseEntity.status(HttpStatus.OK).body(venueResponseMapper.mapToDto(response));
    }

    @GetMapping(path = "/{venueId}/auditoriums")
    @Cacheable(value = "venueAuditoriums", key = "#venueId")
    public ResponseEntity<List<AuditoriumResponse>> findAuditoriumsByVenue(@PathVariable("venueId") UUID venueId) {
        List<AuditoriumResponse> auditoriums = auditoriumService
                .getAuditoriumsByVenue(venueId).stream()
                .map(auditoriumResponseMapper::mapToDto).toList();

        return ResponseEntity.ok(auditoriums);
    }

}
