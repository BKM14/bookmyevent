package com.bfhl.bookmyevent.repository;

import com.bfhl.bookmyevent.domain.models.Venue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface VenueRepository extends JpaRepository<Venue, UUID> {

    Page<Venue> findAllByCity(String city, Pageable pageable);
    Page<Venue> findAllByCityAndNameContaining(String city, String name, Pageable pageable);

}
