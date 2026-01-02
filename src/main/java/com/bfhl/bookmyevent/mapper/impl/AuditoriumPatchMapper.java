package com.bfhl.bookmyevent.mapper.impl;

import com.bfhl.bookmyevent.domain.dtos.PatchAuditoriumDto;
import com.bfhl.bookmyevent.domain.models.Auditorium;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class AuditoriumPatchMapper implements Mapper<Auditorium, PatchAuditoriumDto> {

    private final ModelMapper modelMapper;

    public AuditoriumPatchMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }


    @Override
    public Auditorium mapToEntity(PatchAuditoriumDto patchAuditoriumDto) {
        return modelMapper.map(patchAuditoriumDto, Auditorium.class);
    }

    @Override
    public PatchAuditoriumDto mapToDto(Auditorium auditorium) {
        return modelMapper.map(auditorium, PatchAuditoriumDto.class);
    }
}
