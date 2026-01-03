package com.bfhl.bookmyevent.mapper.impl.venue;

import com.bfhl.bookmyevent.domain.dtos.venue.PatchVenueDto;
import com.bfhl.bookmyevent.domain.models.Venue;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class VenuePatchMapper implements Mapper<Venue, PatchVenueDto> {

    private final ModelMapper modelMapper;

    public VenuePatchMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Venue mapToEntity(PatchVenueDto patchVenueDto) {
        return modelMapper.map(patchVenueDto, Venue.class);
    }

    @Override
    public PatchVenueDto mapToDto(Venue venue) {
        return modelMapper.map(venue, PatchVenueDto.class);
    }
}
