package com.bfhl.bookmyevent.service;

import com.bfhl.bookmyevent.domain.models.Venue;
import com.bfhl.bookmyevent.exception.venue.VenueNotFoundException;
import com.bfhl.bookmyevent.repository.VenueRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class VenueService {

    private final VenueRepository venueRepository;

    public VenueService(VenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }

    public Venue createVenue(Venue venue) {
        return venueRepository.save(venue);
    }

    @Transactional
    public Venue patchVenue(UUID venueId, Venue venue) {
        Venue existingVenue = getVenueOrThrow(venueId);
        if (venue.getCity() != null) existingVenue.setCity(venue.getCity());
        if (venue.getName() != null) existingVenue.setName(venue.getName());
        if (venue.getAddress() != null) existingVenue.setAddress(venue.getAddress());

        return venueRepository.save(existingVenue);
    }

    public Page<Venue> listPaginatedVenues(Pageable pageable) {
        return venueRepository.findAll(pageable);
    }

    @Transactional
    public void deleteVenue(UUID venueId) {
        if (!venueRepository.existsById(venueId)) throw new VenueNotFoundException(venueId);
        venueRepository.deleteById(venueId);
    }

    public Venue getVenueOrThrow(UUID venueId) {
        return venueRepository.findById(venueId).orElseThrow(() -> new VenueNotFoundException(venueId));
    }
}
