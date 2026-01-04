package com.bfhl.bookmyevent.service;

import com.bfhl.bookmyevent.domain.dtos.show.CreateShowDto;
import com.bfhl.bookmyevent.domain.dtos.show.PatchShowDto;
import com.bfhl.bookmyevent.domain.models.Auditorium;
import com.bfhl.bookmyevent.domain.models.Event;
import com.bfhl.bookmyevent.domain.models.Show;
import com.bfhl.bookmyevent.exception.event.EventNotFoundException;
import com.bfhl.bookmyevent.exception.show.*;
import com.bfhl.bookmyevent.exception.auditorium.AuditoriumNotFoundException;
import com.bfhl.bookmyevent.repository.AuditoriumRepository;
import com.bfhl.bookmyevent.repository.EventRepository;
import com.bfhl.bookmyevent.repository.ShowRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ShowService {

    private final ShowRepository showRepository;
    private final AuditoriumRepository auditoriumRepository;
    private final EventRepository eventRepository;
    private final Clock clock;

    public ShowService(ShowRepository showRepository, AuditoriumRepository auditoriumRepository,
                       EventRepository eventRepository, Clock clock) {
        this.showRepository = showRepository;
        this.auditoriumRepository = auditoriumRepository;
        this.eventRepository = eventRepository;
        this.clock = clock;
    }

    public Show findWithVenue(UUID showId) {
        return showRepository.findWithVenue(showId).orElseThrow(() -> new ShowNotFoundException(showId));
    }

    @Transactional
    @CacheEvict(value = {"eventShows", "venueShows", "showSeats", "showDetails"}, allEntries = true)
    public Show createShow(CreateShowDto createShowDto) {
        Event event = getEventOrThrow(createShowDto.getEventId());
        Auditorium auditorium = getAuditoriumOrThrow(createShowDto.getAuditoriumId());

        LocalDateTime endTime = createShowDto.getStartTime().plusMinutes(event.getDurationMinutes());
        checkShowIsInFutureOrThrow(createShowDto.getStartTime());
        checkShowConflictForCreate(auditorium.getId(), createShowDto.getStartTime(), endTime);

        Show show = Show.builder()
                .auditorium(auditorium)
                .event(event)
                .bookingOpen(createShowDto.isBookingOpen())
                .startTime(createShowDto.getStartTime())
                .endTime(endTime).build();

        return showRepository.save(show);
    }

    @Transactional
    public Show openOrCloseBookings(UUID showId, boolean open) {
        Show show = getShowOrThrow(showId);
        show.setBookingOpen(open);
        return showRepository.save(show);
    }

    public Page<Show> listPaginatedShowsByEventId(UUID eventId, Pageable pageable) {
        return showRepository.findAllByEvent_Id(eventId, pageable);
    }

    @Transactional
    public void deleteShow(UUID id) {
        if (!showRepository.existsById(id)) throw new ShowNotFoundException(id);
        showRepository.deleteById(id);
    }

    @Transactional
    @CacheEvict(value = {"eventShows", "venueShows", "showSeats", "showDetails"},
            key = "#id + '_*'")
    public Show patchShow(UUID showId, PatchShowDto patchShowDto) {
        Show existingShow = getShowOrThrow(showId);

        UUID auditoriumId =
                patchShowDto.getAuditoriumId() != null
                        ? patchShowDto.getAuditoriumId()
                        : existingShow.getAuditorium().getId();

        LocalDateTime startTime =
                patchShowDto.getStartTime() != null
                        ? patchShowDto.getStartTime()
                        : existingShow.getStartTime();

        Event event =
                patchShowDto.getEventId() != null
                        ? getEventOrThrow(patchShowDto.getEventId())
                        : existingShow.getEvent();

        boolean bookingOpen =
                patchShowDto.getBookingOpen() != null
                        ? patchShowDto.getBookingOpen()
                        : existingShow.isBookingOpen();

        LocalDateTime endTime =
                startTime.plusMinutes(event.getDurationMinutes());

        checkShowIsInFutureOrThrow(startTime);
        checkShowConflictForUpdate(showId, auditoriumId, startTime, endTime);

        existingShow.setAuditorium(getAuditoriumOrThrow(auditoriumId));
        existingShow.setEvent(event);
        existingShow.setStartTime(startTime);
        existingShow.setEndTime(endTime);
        existingShow.setBookingOpen(bookingOpen);

        return showRepository.save(existingShow);
    }

    private Event getEventOrThrow(UUID eventId) {
        return eventRepository.findById(eventId).orElseThrow(() -> new EventNotFoundException(eventId));
    }

    private Auditorium getAuditoriumOrThrow(UUID auditoriumId) {
        return auditoriumRepository.findById(auditoriumId).orElseThrow(() -> new AuditoriumNotFoundException(auditoriumId));
    }

    public Show getShowOrThrow(UUID id) {
        return showRepository.findById(id).orElseThrow(() -> new ShowNotFoundException(id));
    }

    private void checkShowIsInFutureOrThrow(LocalDateTime localDateTime) {
         if (!localDateTime.isAfter(LocalDateTime.now(clock))) {
             throw new ShowTimeInPastException(localDateTime);
         }
    }

    private void checkShowConflictForCreate(
            UUID auditoriumId,
            LocalDateTime start,
            LocalDateTime end
    ) {
        if (showRepository.existsConflictingShow(auditoriumId, start, end)) {
            throw new ShowTimeConflictException(auditoriumId, start, end);
        }
    }

    private void checkShowConflictForUpdate(
            UUID showId,
            UUID auditoriumId,
            LocalDateTime start,
            LocalDateTime end
    ) {
        if (showRepository.existsConflictingShowExcludingItself(
                showId, auditoriumId, start, end)) {
            throw new ShowTimeConflictException(auditoriumId, start, end);
        }
    }

}
