package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.event.CreateEventDto;
import com.bfhl.bookmyevent.domain.dtos.event.PatchEventDto;
import com.bfhl.bookmyevent.domain.models.Event;
import com.bfhl.bookmyevent.domain.response.EventResponse;
import com.bfhl.bookmyevent.domain.response.ShowResponse;
import com.bfhl.bookmyevent.mapper.impl.event.CreateEventMapper;
import com.bfhl.bookmyevent.mapper.impl.event.EventResponseMapper;
import com.bfhl.bookmyevent.mapper.impl.event.PatchEventMapper;
import com.bfhl.bookmyevent.mapper.impl.show.ShowResponseMapper;
import com.bfhl.bookmyevent.service.EventService;
import com.bfhl.bookmyevent.service.ShowService;
import jakarta.validation.Valid;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/events")
@PreAuthorize("hasRole('USER')")
public class EventController {

    private final EventService eventService;
    private final ShowService showService;
    private final CreateEventMapper createEventMapper;
    private final PatchEventMapper patchEventMapper;
    private final EventResponseMapper eventResponseMapper;
    private final ShowResponseMapper showResponseMapper;

    public EventController(EventService eventService, ShowService showService, CreateEventMapper createEventMapper, PatchEventMapper patchEventMapper, EventResponseMapper eventResponseMapper, ShowResponseMapper showResponseMapper) {
        this.eventService = eventService;
        this.showService = showService;
        this.createEventMapper = createEventMapper;
        this.patchEventMapper = patchEventMapper;
        this.eventResponseMapper = eventResponseMapper;
        this.showResponseMapper = showResponseMapper;
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EventResponse> createEvent(@Valid @RequestBody CreateEventDto createEventDto) {
        Event event = createEventMapper.mapToEntity(createEventDto);
        Event response = eventService.createEvent(event);
        return ResponseEntity.status(HttpStatus.CREATED).body(eventResponseMapper.mapToDto(response));
    }

    @GetMapping
    @Cacheable(value = "events", key = "'all_page_' + #pageable.pageNumber + '_' + #pageable.pageSize")
    public ResponseEntity<Page<EventResponse>> listPaginatedEvents(Pageable pageable) {
        Page<EventResponse> response = eventService.listPaginatedEvents(pageable).map(eventResponseMapper::mapToDto);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EventResponse> patchEvent(@PathVariable UUID id, @Valid @RequestBody PatchEventDto patchEventDto) {
        Event event = patchEventMapper.mapToEntity(patchEventDto);
        Event response = eventService.patchEvent(id, event);
        return ResponseEntity.status(HttpStatus.OK).body(eventResponseMapper.mapToDto(response));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteEvent(@PathVariable UUID id) {
        eventService.deleteEvent(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/{eventId}/shows")
    @Cacheable(value = "eventShows", key = "#eventId + '_page_' + #pageable.pageNumber + '_' + #pageable.pageSize")
    public ResponseEntity<Page<ShowResponse>> listPaginatedShowsByEvent(@PathVariable UUID eventId, Pageable pageable) {
        Page<ShowResponse> response = showService.listPaginatedShowsByEventId(eventId, pageable).map(showResponseMapper::mapToDto);
        return ResponseEntity.ok(response);
    }
}
