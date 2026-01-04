package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.enums.Genre;
import com.bfhl.bookmyevent.domain.enums.Language;
import com.bfhl.bookmyevent.domain.models.Event;
import com.bfhl.bookmyevent.domain.models.Show;
import com.bfhl.bookmyevent.domain.models.Venue;
import com.bfhl.bookmyevent.domain.response.EventResponse;
import com.bfhl.bookmyevent.domain.response.ShowByVenueAndTimeResponse;
import com.bfhl.bookmyevent.domain.response.VenueResponse;
import com.bfhl.bookmyevent.service.SearchService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/search")
@PreAuthorize("hasRole('USER')")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping("/events")
    @Cacheable(value = "eventSearch", key = "#city + '_' + #genre + '_' + #language + '_' + #start + '_' + #end + '_' + #pageable.pageNumber + '_' + #pageable.pageSize")
    public ResponseEntity<Page<EventResponse>> searchEvent(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) Genre genre,
            @RequestParam(required = false) Language language,
            @RequestParam(required = false) LocalDateTime start,
            @RequestParam(required = false) LocalDateTime end,
            Pageable pageable) {
        Page<Event> events = searchService.searchEvents(city, language, genre, start, end, pageable);
        Page<EventResponse> response = events.map(this::eventToEventResponse);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/shows")
    @Cacheable(value = "venueShows", key = "#venueId + '_' + #startTime + '_' + #endTime")
    public ResponseEntity<List<ShowByVenueAndTimeResponse>> getShowsByVenueAndTime(
            @RequestParam UUID venueId,
            @RequestParam LocalDateTime startTime,
            @RequestParam LocalDateTime endTime
            ) {
        List<Show> shows = searchService.getShowsByVenueAndTime(venueId, startTime, endTime);
        List<ShowByVenueAndTimeResponse> response = shows.stream().map(this::showToShowByVenueAndTimeResponse).toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/venues")
    @Cacheable(value = "venueSearch", key = "#city + '_' + #name + '_page_' + #pageable.pageNumber + '_' + #pageable.pageSize")
    public ResponseEntity<Page<VenueResponse>> getVenuesByCity(
            @RequestParam String city,
            @RequestParam(required = false) String name,
            Pageable pageable) {

        Page<Venue> venues = name != null
                ? searchService.getVenuesByCityAndName(city, name, pageable)
                : searchService.getVenuesByCity(city, pageable);

        Page<VenueResponse> response = venues.map(this::venueToVenueResponse);

        return ResponseEntity.ok(response);
    }

    public VenueResponse venueToVenueResponse(Venue venue) {
        return VenueResponse.builder()
                .id(venue.getId())
                .name(venue.getName())
                .address(venue.getAddress())
                .city(venue.getCity())
                .build();
    }

    public ShowByVenueAndTimeResponse showToShowByVenueAndTimeResponse(Show show) {
        return ShowByVenueAndTimeResponse.builder()
                .id(show.getId())
                .venueId(show.getAuditorium().getVenue().getId())
                .eventId(show.getEvent().getId())
                .startTime(show.getStartTime())
                .endTime(show.getEndTime())
                .build();
    }

    public EventResponse eventToEventResponse(Event event) {
        return EventResponse.builder()
                .genre(event.getGenre())
                .title(event.getTitle())
                .rating(event.getRating())
                .description(event.getDescription())
                .durationMinutes(event.getDurationMinutes())
                .language(event.getLanguage())
                .title(event.getTitle())
                .id(event.getId())
                .build();
    }
}
