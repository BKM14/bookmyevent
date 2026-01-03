package com.bfhl.bookmyevent.mapper.impl.venue;

import com.bfhl.bookmyevent.domain.response.VenueResponse;
import com.bfhl.bookmyevent.domain.models.Venue;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class VenueResponseMapper implements Mapper<Venue, VenueResponse> {

    private final ModelMapper modelMapper;

    public VenueResponseMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Venue mapToEntity(VenueResponse venueResponse) {
        return modelMapper.map(venueResponse, Venue.class);
    }

    @Override
    public VenueResponse mapToDto(Venue venue) {
        return modelMapper.map(venue, VenueResponse.class);
    }
}
