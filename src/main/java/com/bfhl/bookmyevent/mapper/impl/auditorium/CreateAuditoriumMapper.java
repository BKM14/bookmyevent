package com.bfhl.bookmyevent.mapper.impl.auditorium;

import com.bfhl.bookmyevent.domain.dtos.auditorium.CreateAuditoriumDto;
import com.bfhl.bookmyevent.domain.models.Auditorium;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class CreateAuditoriumMapper implements Mapper<Auditorium, CreateAuditoriumDto> {

    private final ModelMapper modelMapper;

    public CreateAuditoriumMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Auditorium mapToEntity(CreateAuditoriumDto createAuditoriumDto) {
        return modelMapper.map(createAuditoriumDto, Auditorium.class);
    }

    @Override
    public CreateAuditoriumDto mapToDto(Auditorium auditorium) {
        return modelMapper.map(auditorium, CreateAuditoriumDto.class);
    }
}
