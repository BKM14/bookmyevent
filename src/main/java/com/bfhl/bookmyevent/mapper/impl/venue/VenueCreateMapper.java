package com.bfhl.bookmyevent.mapper.impl.venue;

import com.bfhl.bookmyevent.domain.dtos.venue.RegisterVenueDto;
import com.bfhl.bookmyevent.domain.models.Venue;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class VenueCreateMapper implements Mapper<Venue, RegisterVenueDto> {

    private final ModelMapper modelMapper;

    public VenueCreateMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }


    @Override
    public Venue mapToEntity(RegisterVenueDto registerVenueDto) {
        return modelMapper.map(registerVenueDto, Venue.class);
    }

    @Override
    public RegisterVenueDto mapToDto(Venue venue) {
        return modelMapper.map(venue, RegisterVenueDto.class);
    }
}
