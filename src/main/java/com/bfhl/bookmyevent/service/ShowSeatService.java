package com.bfhl.bookmyevent.service;

import com.bfhl.bookmyevent.domain.dtos.showSeat.CreateShowSeatBulkDto;
import com.bfhl.bookmyevent.domain.dtos.showSeat.CreateShowSeatDto;
import com.bfhl.bookmyevent.domain.models.Seat;
import com.bfhl.bookmyevent.domain.models.Show;
import com.bfhl.bookmyevent.domain.models.ShowSeat;
import com.bfhl.bookmyevent.domain.response.ShowSeatResponse;
import com.bfhl.bookmyevent.exception.seat.SeatNotFoundException;
import com.bfhl.bookmyevent.exception.show.ShowNotFoundException;
import com.bfhl.bookmyevent.exception.showSeat.InvalidPriceException;
import com.bfhl.bookmyevent.exception.showSeat.InvalidShowSeatException;
import com.bfhl.bookmyevent.exception.showSeat.ShowSeatAlreadyExistsException;
import com.bfhl.bookmyevent.exception.showSeat.ShowSeatNotFoundException;
import com.bfhl.bookmyevent.repository.SeatRepository;
import com.bfhl.bookmyevent.repository.ShowRepository;
import com.bfhl.bookmyevent.repository.ShowSeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ShowSeatService {

    private final ShowSeatRepository showSeatRepository;
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;

    public ShowSeatService(ShowSeatRepository showSeatRepository, ShowRepository showRepository, SeatRepository seatRepository) {
        this.showSeatRepository = showSeatRepository;
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
    }

    public List<ShowSeat> getAllSeatsForShow(UUID showId) {
        return showSeatRepository.findAllSeatsByShow_Id(showId);
    }

    @Transactional
    public List<ShowSeatResponse> bulkCreateSeatsForShow(CreateShowSeatBulkDto createShowSeatBulkDto) {
        validateShowSeatForPricesAndDuplicates(createShowSeatBulkDto.getShowId(), createShowSeatBulkDto.getShowSeats());

        Show show = getShowOrThrow(createShowSeatBulkDto.getShowId());
        Map<UUID, Seat> seatsById = seatRepository.findAllById(
                createShowSeatBulkDto.getShowSeats().stream().map(CreateShowSeatDto::getSeatId).toList()
        ).stream().collect(Collectors.toMap(Seat::getId, s -> s));
        Set<UUID> existingSeatIds = showSeatRepository.findSeatIdsByShow_Id(createShowSeatBulkDto.getShowId());

        List<ShowSeat> showSeats = createShowSeatBulkDto.getShowSeats()
                .stream()
                .map(showSeat
                        -> createShowSeatToShowSeat(showSeat, show, seatsById, existingSeatIds))
                .toList();

        List<ShowSeat> response = showSeatRepository.saveAll(showSeats);
        return response.stream().map(this::showSeatToShowSeatResponse).toList();
    }

    @Transactional
    public ShowSeatResponse changeShowSeatPrice(UUID showSeatId, BigDecimal price) {
        validateShowSeatPrice(price);
        ShowSeat existingShowSeat = getShowSeatOrThrow(showSeatId);
        existingShowSeat.setPrice(price);
        return showSeatToShowSeatResponse(showSeatRepository.save(existingShowSeat));
    }

    @Transactional
    public void deleteShowSeat(UUID showSeatId) {
        if (!showSeatRepository.existsById(showSeatId)) throw new ShowSeatNotFoundException(showSeatId);
        showSeatRepository.deleteById(showSeatId);
    }

    public ShowSeatResponse getShowSeatResponseOrThrow(UUID showSeatId) {
        return showSeatToShowSeatResponse(
            showSeatRepository.findById(showSeatId).orElseThrow(() -> new ShowSeatNotFoundException(showSeatId))
        );
    }

    private ShowSeat getShowSeatOrThrow(UUID showSeatId) {
        return showSeatRepository.findById(showSeatId).orElseThrow(() -> new ShowSeatNotFoundException(showSeatId));
    }

    public ShowSeat createShowSeatToShowSeat(CreateShowSeatDto createShowSeatDto, Show show, Map<UUID, Seat> seatsById, Set<UUID> existingSeatIdsForShowId) {
        Seat seat = seatsById.get(createShowSeatDto.getSeatId());

        if (seat == null) throw new SeatNotFoundException(createShowSeatDto.getSeatId());
        if (!show.getAuditorium().getId().equals(seat.getAuditorium().getId())) throw new InvalidShowSeatException(seat.getId(), show.getId());
        if (existingSeatIdsForShowId.contains(seat.getId())) throw new ShowSeatAlreadyExistsException(show.getId(), seat.getId());

        return ShowSeat.builder()
                .show(show)
                .seat(seat)
                .status(createShowSeatDto.getStatus())
                .price(createShowSeatDto.getPrice())
                .build();
    }

    public ShowSeatResponse showSeatToShowSeatResponse(ShowSeat showSeat) {
        return ShowSeatResponse.builder()
                .showId(showSeat.getShow().getId())
                .seatId(showSeat.getSeat().getId())
                .status(showSeat.getStatus())
                .price(showSeat.getPrice())
                .id(showSeat.getId())
                .build();
    }

    private Show getShowOrThrow(UUID showId) {
        return showRepository.findById(showId).orElseThrow(() -> new ShowNotFoundException(showId));
    }

    private void validateShowSeatForPricesAndDuplicates(UUID showId, List<CreateShowSeatDto> seats) {
        Set<UUID> seen = new HashSet<>();
        seats.forEach(s -> {
            if (!seen.add(s.getSeatId())) {
                throw new ShowSeatAlreadyExistsException(showId, s.getSeatId());
            }

            validateShowSeatPrice(s.getPrice());
        });
    }

    private void validateShowSeatPrice(BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPriceException(price);
        }
    }

}
