package com.bfhl.bookmyevent.mapper.impl.event;

import com.bfhl.bookmyevent.domain.dtos.event.PatchEventDto;
import com.bfhl.bookmyevent.domain.models.Event;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class PatchEventMapper implements Mapper<Event, PatchEventDto> {

    private final ModelMapper modelMapper;

    public PatchEventMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Event mapToEntity(PatchEventDto patchEventDto) {
        return modelMapper.map(patchEventDto, Event.class);
    }

    @Override
    public PatchEventDto mapToDto(Event event) {
        return modelMapper.map(event, PatchEventDto.class);
    }
}
