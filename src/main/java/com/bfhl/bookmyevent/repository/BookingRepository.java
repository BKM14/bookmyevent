package com.bfhl.bookmyevent.repository;

import com.bfhl.bookmyevent.domain.enums.BookingStatus;
import com.bfhl.bookmyevent.domain.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BookingRepository extends JpaRepository<Booking, UUID> {

    List<Booking> findAllByUser_Id(UUID userId);
    List<Booking> findAllByShow_Id(UUID showId);
    List<Booking> findAllByStatus(BookingStatus bookingStatus);
    Optional<Booking> findByIdAndUser_Id(UUID bookingId, UUID userId);

}
