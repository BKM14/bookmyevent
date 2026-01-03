package com.bfhl.bookmyevent.repository;

import com.bfhl.bookmyevent.domain.enums.SeatStatus;
import com.bfhl.bookmyevent.domain.models.ShowSeat;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat, UUID> {

    Set<UUID> findSeatIdsByShow_Id(UUID showId);

    List<ShowSeat> findAllSeatsByShow_Id(UUID showId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT s FROM ShowSeat s
        WHERE s.id IN :showSeatIds
        AND s.status = :status
        AND s.show.id = :showId
    """)
    List<ShowSeat> findByIdInAndStatus(List<UUID> showSeatIds, SeatStatus status, UUID showId);
}
