package com.bfhl.bookmyevent.mapper.impl.show;

import com.bfhl.bookmyevent.domain.dtos.show.PatchShowDto;
import com.bfhl.bookmyevent.domain.models.Show;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class PatchShowMapper implements Mapper<Show, PatchShowDto> {

    private final ModelMapper modelMapper;

    public PatchShowMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Show mapToEntity(PatchShowDto patchShowDto) {
        return modelMapper.map(patchShowDto, Show.class);
    }

    @Override
    public PatchShowDto mapToDto(Show show) {
        return modelMapper.map(show, PatchShowDto.class);
    }
}
