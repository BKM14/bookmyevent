package com.bfhl.bookmyevent.service;

import com.bfhl.bookmyevent.domain.enums.SeatCategory;
import com.bfhl.bookmyevent.domain.models.Auditorium;
import com.bfhl.bookmyevent.domain.models.Seat;
import com.bfhl.bookmyevent.exception.seat.SeatConflictException;
import com.bfhl.bookmyevent.exception.auditorium.AuditoriumNotFoundException;
import com.bfhl.bookmyevent.exception.auditorium.AuditoriumNotProvidedException;
import com.bfhl.bookmyevent.exception.seat.SeatNotFoundException;
import com.bfhl.bookmyevent.repository.AuditoriumRepository;
import com.bfhl.bookmyevent.repository.SeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class SeatService {

    private final SeatRepository seatRepository;
    private final AuditoriumRepository auditoriumRepository;

    public SeatService(SeatRepository seatRepository, AuditoriumRepository auditoriumRepository) {
        this.seatRepository = seatRepository;
        this.auditoriumRepository = auditoriumRepository;
    }

    @Transactional
    public Seat createSeat(Seat seat) {
        if (seat.getAuditorium() == null) throw new AuditoriumNotProvidedException();
        if (seatRepository.existsSeat(seat.getAuditorium().getId(), seat.getRowLabel(), seat.getSeatNumber())) {
            throw new SeatConflictException(seat.getAuditorium().getId(), seat.getRowLabel(), seat.getSeatNumber());
        }

        Auditorium auditorium = getAuditoriumOrThrow(seat.getAuditorium().getId());
        seat.setAuditorium(auditorium);
        return seatRepository.save(seat);
    }

    @Transactional
    public void deleteSeat(UUID seatId) {
        if (!seatRepository.existsById(seatId)) throw new SeatNotFoundException(seatId);
        seatRepository.deleteById(seatId);
    }

    @Transactional
    public Seat patchSeat(UUID seatId, Seat seat) {
        Seat existingSeat = getSeatOrThrow(seatId);

        String newRowLabel = seat.getRowLabel() != null ? seat.getRowLabel() : existingSeat.getRowLabel();
        Integer newSeatNumber = seat.getSeatNumber() != null ? seat.getSeatNumber() : existingSeat.getSeatNumber();
        SeatCategory newSeatCategory = seat.getSeatCategory() != null ? seat.getSeatCategory() : existingSeat.getSeatCategory();
        UUID newAuditoriumId = seat.getAuditorium() != null
                ? seat.getAuditorium().getId() : existingSeat.getAuditorium().getId();

        if (seatRepository.existsSeatExcludingItself(existingSeat.getId(), newAuditoriumId, newRowLabel, newSeatNumber)) throw new SeatConflictException(newAuditoriumId, newRowLabel, newSeatNumber);

        existingSeat.setSeatNumber(newSeatNumber);
        existingSeat.setSeatCategory(newSeatCategory);
        existingSeat.setRowLabel(newRowLabel);
        existingSeat.setAuditorium(getAuditoriumOrThrow(newAuditoriumId));

        return seatRepository.save(existingSeat);
    }

    private Auditorium getAuditoriumOrThrow(UUID auditoriumId) {
        return auditoriumRepository.findById(auditoriumId).orElseThrow(() -> new AuditoriumNotFoundException(auditoriumId));
    }

    public Seat getSeatOrThrow(UUID seatId) {
        return seatRepository.findById(seatId).orElseThrow(() -> new SeatNotFoundException(seatId));
    }

}
