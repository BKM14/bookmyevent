package com.bfhl.bookmyevent.service;

import com.bfhl.bookmyevent.domain.dtos.auditorium.CreateAuditoriumDto;
import com.bfhl.bookmyevent.domain.models.Auditorium;
import com.bfhl.bookmyevent.domain.models.Seat;
import com.bfhl.bookmyevent.domain.models.Venue;
import com.bfhl.bookmyevent.exception.venue.VenueNotFoundException;
import com.bfhl.bookmyevent.exception.auditorium.AuditoriumNotFoundException;
import com.bfhl.bookmyevent.mapper.impl.auditorium.CreateAuditoriumMapper;
import com.bfhl.bookmyevent.repository.AuditoriumRepository;
import com.bfhl.bookmyevent.repository.SeatRepository;
import com.bfhl.bookmyevent.repository.VenueRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AuditoriumService {

    private final AuditoriumRepository auditoriumRepository;
    private final VenueRepository venueRepository;
    private final CreateAuditoriumMapper createAuditoriumMapper;
    private final SeatRepository seatRepository;

    public AuditoriumService(AuditoriumRepository auditoriumRepository, VenueRepository venueRepository, CreateAuditoriumMapper createAuditoriumMapper, SeatRepository seatRepository) {
        this.auditoriumRepository = auditoriumRepository;
        this.venueRepository = venueRepository;
        this.createAuditoriumMapper = createAuditoriumMapper;
        this.seatRepository = seatRepository;
    }

    public Auditorium createAuditorium(CreateAuditoriumDto createAuditoriumDto) {
        Venue venue = getVenueOrThrow(createAuditoriumDto.getVenueId());
        Auditorium auditorium = createAuditoriumMapper.mapToEntity(createAuditoriumDto);
        auditorium.setId(null);
        auditorium.setVenue(venue);
        return auditoriumRepository.save(auditorium);
    }

    public List<Auditorium> getAuditoriumsByVenue(UUID venueId) {
        return auditoriumRepository.findAllByVenue_Id(venueId);
    }

    public List<Seat> getSeatsByAuditorium(UUID auditoriumId) {
        return seatRepository.findAllByAuditorium_Id(auditoriumId);
    }

    public Auditorium patchAuditorium(UUID id, Auditorium auditorium) {
        Auditorium existingAuditorium = getAuditoriumOrThrow(id);
        if (auditorium.getName() != null) existingAuditorium.setName(auditorium.getName());
        if (auditorium.getTotalSeats() != null) existingAuditorium.setTotalSeats(auditorium.getTotalSeats());

        return auditoriumRepository.save(existingAuditorium);
    }

    private Venue getVenueOrThrow(UUID venueId) {
        return venueRepository.findById(venueId).orElseThrow(() -> new VenueNotFoundException(venueId));
    }

    public void deleteAuditorium(UUID id) {
        if (!auditoriumRepository.existsById(id)) throw new AuditoriumNotFoundException(id);
        auditoriumRepository.deleteById(id);
    }

    public Auditorium getAuditoriumOrThrow(UUID auditoriumId) {
        return auditoriumRepository.findById(auditoriumId).orElseThrow(() -> new AuditoriumNotFoundException(auditoriumId));
    }
}
