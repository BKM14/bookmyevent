package com.bfhl.bookmyevent.service;

import com.bfhl.bookmyevent.domain.dtos.booking.CreateBookingDto;
import com.bfhl.bookmyevent.domain.dtos.notification.BookingConfirmedEvent;
import com.bfhl.bookmyevent.domain.enums.BookingStatus;
import com.bfhl.bookmyevent.domain.enums.SeatStatus;
import com.bfhl.bookmyevent.domain.models.*;
import com.bfhl.bookmyevent.domain.response.BookingResponse;
import com.bfhl.bookmyevent.exception.booking.BookingAlreadyConfirmedException;
import com.bfhl.bookmyevent.exception.booking.BookingNotFoundException;
import com.bfhl.bookmyevent.exception.show.ShowBookingNotOpenException;
import com.bfhl.bookmyevent.exception.show.ShowNotFoundException;
import com.bfhl.bookmyevent.exception.showSeat.ShowSeatNotAvailableException;
import com.bfhl.bookmyevent.notification.NotificationProducerService;
import com.bfhl.bookmyevent.repository.BookedSeatRepository;
import com.bfhl.bookmyevent.repository.BookingRepository;
import com.bfhl.bookmyevent.repository.ShowRepository;
import com.bfhl.bookmyevent.repository.ShowSeatRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;
    private final BookedSeatRepository bookedSeatRepository;
    private final NotificationProducerService notificationProducerService;

    public BookingService(BookingRepository bookingRepository, ShowRepository showRepository, ShowSeatRepository showSeatRepository, BookedSeatRepository bookedSeatRepository, NotificationProducerService notificationProducerService) {
        this.bookingRepository = bookingRepository;
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
        this.bookedSeatRepository = bookedSeatRepository;
        this.notificationProducerService = notificationProducerService;
    }

    @Transactional
    public BookingResponse createBooking(CreateBookingDto createBookingDto, User user) {
        Show show = getShowOrThrow(createBookingDto.getShowId());
        if (!show.isBookingOpen()) throw new ShowBookingNotOpenException(createBookingDto.getShowId());

        List<UUID> showSeatList = createBookingDto.getShowSeatIds();
        List<ShowSeat> seatsForShow = showSeatRepository.findByIdInAndStatus(showSeatList, SeatStatus.AVAILABLE, createBookingDto.getShowId());
        if (seatsForShow.size() != showSeatList.size()) throw new ShowSeatNotAvailableException();

        seatsForShow.forEach(showSeat -> showSeat.setStatus(SeatStatus.LOCKED));
        Booking booking = createBookingDtoToBooking(createBookingDto, user);
        Booking savedBooking = bookingRepository.save(booking);

        List<BookedSeat> seatsToSave = new ArrayList<>();
        seatsForShow.forEach(showSeat -> {
            BookedSeat bookedSeat = BookedSeat.builder()
                    .booking(savedBooking)
                    .showSeat(showSeat)
                    .build();

            seatsToSave.add(bookedSeat);
        });
        showSeatRepository.saveAll(seatsForShow);
        bookedSeatRepository.saveAll(seatsToSave);

        return bookingToBookingResponse(savedBooking);
    }

    public BookingResponse getBooking(UUID id, User user) {
        return bookingToBookingResponse(getBookingOrThrow(id, user));
    }

    public List<BookingResponse> getUserBookings(User user) {
        List<Booking> bookings = bookingRepository.findAllByUser_Id(user.getId());
        return bookings.stream().map(this::bookingToBookingResponse).toList();
    }

    public Booking createBookingDtoToBooking(CreateBookingDto createBookingDto, User user) {
        return Booking.builder()
                .show(getShowOrThrow(createBookingDto.getShowId()))
                .user(user)
                .status(BookingStatus.INITIATED)
                .build();
    }

    public BookingResponse bookingToBookingResponse(Booking booking) {
        return BookingResponse.builder()
                .userId(booking.getUser().getId())
                .show_id(booking.getShow().getId())
                .id(booking.getId())
                .createdAt(booking.getCreatedAt())
                .status(booking.getStatus())
                .build();
    }

    @Transactional
    @CacheEvict(value = "showSeats", key = "#booking.show.id")
    public void confirmBookingViaWebhook(UUID bookingId) {
        Booking booking = getBookingOrThrow(bookingId);

        if (booking.getStatus().equals(BookingStatus.CONFIRMED)) throw new BookingAlreadyConfirmedException(bookingId, booking.getUser().getId());

        booking.setStatus(BookingStatus.CONFIRMED);
        bookingRepository.save(booking);

        List<BookedSeat> bookedSeats = bookedSeatRepository.findAllByBooking_Id(bookingId);
        List<ShowSeat> seatsToUpdate = bookedSeats.stream().map(BookedSeat::getShowSeat).toList();

        seatsToUpdate.forEach(showSeat -> showSeat.setStatus(SeatStatus.BOOKED));
        showSeatRepository.saveAll(seatsToUpdate);

        BookingConfirmedEvent bookingConfirmedEvent = createBookingConfirmedEvent(booking, bookedSeats);
        notificationProducerService.sendBookingConfirmedEvent(bookingConfirmedEvent);
    }

    private Show getShowOrThrow(UUID id) {
        return showRepository.findById(id).orElseThrow(() -> new ShowNotFoundException(id));
    }

    private Booking getBookingOrThrow(UUID id, User user) {
        return bookingRepository.findByIdAndUser_Id(id, user.getId())
                .orElseThrow(() -> new BookingNotFoundException(id, user.getId()));
    }

    private Booking getBookingOrThrow(UUID id) {
        return bookingRepository.findById(id).orElseThrow(() -> new BookingNotFoundException(id, null));
    }

    private BookingConfirmedEvent createBookingConfirmedEvent(Booking booking, List<BookedSeat> bookedSeats) {
        // Input validation
        Objects.requireNonNull(booking, "Booking cannot be null");
        Objects.requireNonNull(bookedSeats, "Booked seats cannot be null");

        Show show = Objects.requireNonNull(booking.getShow(), "Booking must have a show");
        User user = Objects.requireNonNull(booking.getUser(), "Booking must have a user");

        // Safe venue name extraction
        String venueName = Optional.ofNullable(show.getAuditorium())
                .map(Auditorium::getVenue)
                .map(Venue::getName)
                .orElse("Unknown Venue");

        // Safe seat info creation
        List<BookingConfirmedEvent.BookedSeatInfo> seatInfos = bookedSeats.stream()
                .filter(Objects::nonNull)
                .map(this::createSeatInfoSafely)
                .filter(Objects::nonNull)
                .toList();

        return BookingConfirmedEvent.builder()
                .id(booking.getId())
                .userId(user.getId())
                .userEmail(Optional.ofNullable(user.getEmail()).orElse(""))
                .userPhone(Optional.ofNullable(user.getMobile()).orElse(""))
                .showId(show.getId())
                .eventTitle(Optional.ofNullable(show.getEvent())
                        .map(Event::getTitle)
                        .orElse("Unknown Event"))
                .venueName(venueName)
                .showTime(show.getStartTime())
                .seats(seatInfos)
                .bookingTime(booking.getCreatedAt())
                .build();
    }

    private BookingConfirmedEvent.BookedSeatInfo createSeatInfoSafely(BookedSeat bs) {
        return Optional.ofNullable(bs.getShowSeat())
                .map(ShowSeat::getSeat)
                .map(seat -> BookingConfirmedEvent.BookedSeatInfo.builder()
                        .seatLabel(seat.getRowLabel() + seat.getSeatNumber())
                        .seatCategory(Optional.ofNullable(seat.getSeatCategory())
                                .map(Enum::name)
                                .orElse("UNKNOWN"))
                        .price(bs.getShowSeat().getPrice())
                        .build())
                .orElseGet(() -> null);
    }

}
