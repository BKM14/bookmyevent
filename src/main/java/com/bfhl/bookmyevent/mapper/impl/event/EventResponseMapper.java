package com.bfhl.bookmyevent.mapper.impl.event;

import com.bfhl.bookmyevent.domain.models.Event;
import com.bfhl.bookmyevent.domain.response.EventResponse;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class EventResponseMapper implements Mapper<Event, EventResponse> {

    private final ModelMapper modelMapper;

    public EventResponseMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Event mapToEntity(EventResponse eventResponse) {
        return modelMapper.map(eventResponse, Event.class);
    }

    @Override
    public EventResponse mapToDto(Event event) {
        return modelMapper.map(event, EventResponse.class);
    }
}
