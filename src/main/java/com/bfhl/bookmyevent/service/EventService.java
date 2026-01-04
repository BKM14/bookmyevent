package com.bfhl.bookmyevent.service;

import com.bfhl.bookmyevent.domain.models.Event;
import com.bfhl.bookmyevent.exception.event.EventNotFoundException;
import com.bfhl.bookmyevent.repository.EventRepository;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @CacheEvict(value = {"events", "eventSearch"}, allEntries = true)
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    public Page<Event> listPaginatedEvents(Pageable pageable) {
        return eventRepository.findAll(pageable);
    }

    @Transactional
    @CacheEvict(value = {"eventSearch", "eventShows"}, key = "#id + '_*'")
    public Event patchEvent(UUID id, Event event) {
        Event existing = getEventOrThrow(id);
        if (event.getTitle() != null) existing.setTitle(event.getTitle());
        if (event.getDescription() != null) existing.setDescription(event.getDescription());
        if (event.getGenre() != null) existing.setGenre(event.getGenre());
        if (event.getLanguage() != null) existing.setLanguage(event.getLanguage());
        if (event.getRating() != null) existing.setRating(event.getRating());
        if (event.getDurationMinutes() != null) existing.setDurationMinutes(event.getDurationMinutes());

        return eventRepository.save(existing);
    }

    @Transactional
    @CacheEvict(value = {"events", "eventSearch", "eventShows"}, allEntries = true)
    public void deleteEvent(UUID id) {
        getEventOrThrow(id);
        eventRepository.deleteById(id);
    }

    private Event getEventOrThrow(UUID id) {
        return eventRepository.findById(id).orElseThrow(() -> new EventNotFoundException(id));
    }
}
