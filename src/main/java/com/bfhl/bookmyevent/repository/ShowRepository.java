package com.bfhl.bookmyevent.repository;

import com.bfhl.bookmyevent.domain.models.Show;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ShowRepository extends JpaRepository<Show, UUID> {

    @Query("""
    SELECT COUNT(s) > 0
    FROM Show s
    WHERE s.id <> :showId
      AND s.auditorium.id = :auditoriumId
      AND s.startTime < :newEnd
      AND s.endTime   > :newStart
    """)
    boolean existsConflictingShowExcludingItself(UUID showId, UUID auditoriumId, LocalDateTime newStart, LocalDateTime newEnd);

    @Query("""
    SELECT COUNT(s) > 0
    FROM Show s
    WHERE s.auditorium.id = :auditoriumId
      AND s.startTime < :newEnd
      AND s.endTime   > :newStart
    """)
    boolean existsConflictingShow(UUID auditoriumId, LocalDateTime newStart, LocalDateTime newEnd);

    Page<Show> findAllByEvent_Id(UUID eventId, Pageable pageable);

    @Query("""
        SELECT s
        FROM Show s
        JOIN FETCH s.auditorium a
        JOIN FETCH a.venue
        WHERE s.id = :id
    """)
    Optional<Show> findWithVenue(UUID id);

    @Query("""
        SELECT DISTINCT s
        FROM Show s
        JOIN FETCH s.auditorium a
        JOIN FETCH a.venue v
        WHERE s.startTime >= :start
        AND s.startTime <= :end
        AND v.id = :venueId
    """)
    List<Show> findAllByVenueAndTime(@Param("venueId") UUID venueId, @Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}
