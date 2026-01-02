package com.bfhl.bookmyevent.repository;

import com.bfhl.bookmyevent.domain.models.Show;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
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
}
