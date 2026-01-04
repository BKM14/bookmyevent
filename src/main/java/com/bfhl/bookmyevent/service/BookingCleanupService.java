package com.bfhl.bookmyevent.service;

import com.bfhl.bookmyevent.domain.enums.BookingStatus;
import com.bfhl.bookmyevent.domain.enums.SeatStatus;
import com.bfhl.bookmyevent.domain.models.BookedSeat;
import com.bfhl.bookmyevent.domain.models.Booking;
import com.bfhl.bookmyevent.domain.models.ShowSeat;
import com.bfhl.bookmyevent.repository.BookedSeatRepository;
import com.bfhl.bookmyevent.repository.BookingRepository;
import com.bfhl.bookmyevent.repository.ShowSeatRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingCleanupService {

    private final Clock clock;
    private final BookingRepository bookingRepository;
    private final BookedSeatRepository bookedSeatRepository;
    private final ShowSeatRepository showSeatRepository;

    public BookingCleanupService(Clock clock, BookingRepository bookingRepository, BookedSeatRepository bookedSeatRepository, ShowSeatRepository showSeatRepository) {
        this.clock = clock;
        this.bookingRepository = bookingRepository;
        this.bookedSeatRepository = bookedSeatRepository;
        this.showSeatRepository = showSeatRepository;
    }

    @Scheduled(fixedRate = 60000)
    @Transactional
    public void releaseExpiredLocks() {
        LocalDateTime expiryTime = LocalDateTime.now(clock).minusMinutes(10);

        List<Booking> expiredBookings = bookingRepository.findExpiredBookings(expiryTime);

        expiredBookings.forEach(expiredBooking -> {
            expiredBooking.setStatus(BookingStatus.EXPIRED);
            bookingRepository.save(expiredBooking);

            List<BookedSeat> bookedSeats = bookedSeatRepository.findAllByBooking_Id(expiredBooking.getId());
            List<ShowSeat> seatsToRelease = bookedSeats.stream().map(BookedSeat::getShowSeat).toList();

            seatsToRelease.forEach(seat -> seat.setStatus(SeatStatus.AVAILABLE));
            showSeatRepository.saveAll(seatsToRelease);
        });
    }

}
