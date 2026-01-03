package com.bfhl.bookmyevent.mapper.impl.event;

import com.bfhl.bookmyevent.domain.dtos.event.CreateEventDto;
import com.bfhl.bookmyevent.domain.models.Event;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class CreateEventMapper implements Mapper<Event, CreateEventDto> {

    private final ModelMapper modelMapper;

    public CreateEventMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Event mapToEntity(CreateEventDto createEventDto) {
        return modelMapper.map(createEventDto, Event.class);
    }

    @Override
    public CreateEventDto mapToDto(Event event) {
        return modelMapper.map(event, CreateEventDto.class);
    }
}
