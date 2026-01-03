package com.bfhl.bookmyevent.mapper.impl.auditorium;

import com.bfhl.bookmyevent.domain.models.Auditorium;
import com.bfhl.bookmyevent.domain.response.AuditoriumResponse;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class AuditoriumResponseMapper implements Mapper<Auditorium, AuditoriumResponse> {

    private final ModelMapper modelMapper;

    public AuditoriumResponseMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Auditorium mapToEntity(AuditoriumResponse auditoriumResponse) {
        return modelMapper.map(auditoriumResponse, Auditorium.class);
    }

    @Override
    public AuditoriumResponse mapToDto(Auditorium auditorium) {
        return modelMapper.map(auditorium, AuditoriumResponse.class);
    }
}
