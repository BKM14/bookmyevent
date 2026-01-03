package com.bfhl.bookmyevent.service;

import com.bfhl.bookmyevent.domain.dtos.bookedSeat.CreateBookedSeatDto;
import com.bfhl.bookmyevent.domain.models.BookedSeat;
import com.bfhl.bookmyevent.repository.BookedSeatRepository;
import com.bfhl.bookmyevent.repository.ShowSeatRepository;
import org.springframework.stereotype.Service;

@Service
public class BookedSeatService {

    private final BookedSeatRepository bookedSeatRepository;
    private final ShowSeatRepository showSeatRepository;

    public BookedSeatService(BookedSeatRepository bookedSeatRepository, ShowSeatRepository showSeatRepository) {
        this.bookedSeatRepository = bookedSeatRepository;
        this.showSeatRepository = showSeatRepository;
    }


//    public BookedSeat createBookedSeatDtoToBookedSeat(CreateBookedSeatDto createBookedSeatDto) {
//        return BookedSeat.builder()
//                .
//                .build();
//    }

}
