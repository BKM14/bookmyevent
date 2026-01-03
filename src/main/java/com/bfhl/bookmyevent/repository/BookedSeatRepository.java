package com.bfhl.bookmyevent.repository;

import com.bfhl.bookmyevent.domain.models.BookedSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BookedSeatRepository extends JpaRepository<BookedSeat, UUID> {

    List<BookedSeat> findAllByBooking_Id(UUID bookingId);

}
