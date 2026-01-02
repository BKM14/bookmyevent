package com.bfhl.bookmyevent.repository;

import com.bfhl.bookmyevent.domain.models.Auditorium;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AuditoriumRepository extends JpaRepository<Auditorium, UUID> {

    List<Auditorium> findAllByVenue_Id(UUID venueId);

}
