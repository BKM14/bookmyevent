package com.bfhl.bookmyevent.repository;

import com.bfhl.bookmyevent.domain.models.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat, UUID> {

    Set<UUID> findSeatIdsByShow_Id(UUID showId);

    List<ShowSeat> findAllSeatsByShow_Id(UUID showId);
}
