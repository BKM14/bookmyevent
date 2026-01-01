package com.bfhl.bookmyevent.mapper.impl;

import com.bfhl.bookmyevent.domain.dtos.VenueResponseDto;
import com.bfhl.bookmyevent.domain.models.Venue;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class VenueResponseMapper implements Mapper<Venue, VenueResponseDto> {

    private final ModelMapper modelMapper;

    public VenueResponseMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Venue mapToEntity(VenueResponseDto venueResponseDto) {
        return modelMapper.map(venueResponseDto, Venue.class);
    }

    @Override
    public VenueResponseDto mapToDto(Venue venue) {
        return modelMapper.map(venue, VenueResponseDto.class);
    }
}
