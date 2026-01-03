package com.bfhl.bookmyevent.repository;

import com.bfhl.bookmyevent.domain.models.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SeatRepository extends JpaRepository<Seat, UUID> {

    @Query("""
        SELECT count(s) > 0
        FROM Seat s WHERE
        s.auditorium.id = :auditoriumId
        AND s.rowLabel = :rowLabel
        AND s.seatNumber = :seatNumber
    """)
    boolean existsSeat(UUID auditoriumId, String rowLabel, Integer seatNumber);


    @Query("""
        SELECT count(s) > 0
        FROM Seat s WHERE
        s.id <> :seatId
        AND s.auditorium.id = :auditoriumId
        AND s.rowLabel = :rowLabel
        AND s.seatNumber = :seatNumber
    """)
    boolean existsSeatExcludingItself(
            UUID seatId,
            UUID auditoriumId,
            String rowLabel,
            Integer seatNumber
    );

    List<Seat> findAllByAuditorium_Id(UUID auditoriumId);
}
