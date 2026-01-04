package com.bfhl.bookmyevent.service;

import com.bfhl.bookmyevent.domain.dtos.search.EventSpecifications;
import com.bfhl.bookmyevent.domain.enums.Genre;
import com.bfhl.bookmyevent.domain.enums.Language;
import com.bfhl.bookmyevent.domain.models.Event;
import com.bfhl.bookmyevent.domain.models.Show;
import com.bfhl.bookmyevent.domain.models.Venue;
import com.bfhl.bookmyevent.repository.EventRepository;
import com.bfhl.bookmyevent.repository.ShowRepository;
import com.bfhl.bookmyevent.repository.VenueRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class SearchService {


    private final EventRepository eventRepository;
    private final ShowRepository showRepository;
    private final VenueRepository venueRepository;

    public SearchService(EventRepository eventRepository, ShowRepository showRepository, VenueRepository venueRepository) {
        this.eventRepository = eventRepository;
        this.showRepository = showRepository;
        this.venueRepository = venueRepository;
    }

    public Page<Event> searchEvents(String city, Language language, Genre genre, LocalDateTime start, LocalDateTime end, Pageable pageable) {

        Specification<Event> spec = Specification
                .where(EventSpecifications.hasGenre(genre))
                .and(EventSpecifications.hasLanguage(language))
                .and(EventSpecifications.isInCity(city))
                .and(EventSpecifications.betweenDates(start, end));

        return eventRepository.findAll(spec, pageable);

    }

    @Cacheable(value = "venueShows", key = "#venueId + '_' + T(java.time.LocalDateTime).now().toLocalDate() + '_' + #startTime.hour + '_' + #endTime.hour")
    public List<Show> getShowsByVenueAndTime(UUID venueId, LocalDateTime startRange, LocalDateTime endRange) {
        return showRepository.findAllByVenueAndTime(venueId, startRange, endRange);
    }

    public Page<Venue> getVenuesByCity(String city, Pageable pageable) {
        return venueRepository.findAllByCity(city, pageable);
    }

    public Page<Venue> getVenuesByCityAndName(String city, String name, Pageable pageable) {
        return venueRepository.findAllByCityAndNameContaining(city, name, pageable);
    }
}
