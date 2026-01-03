package com.bfhl.bookmyevent.mapper.impl.show;

import com.bfhl.bookmyevent.domain.models.Show;
import com.bfhl.bookmyevent.domain.response.ShowResponse;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class ShowResponseMapper implements Mapper<Show, ShowResponse> {

    private final ModelMapper modelMapper;

    public ShowResponseMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Show mapToEntity(ShowResponse showResponse) {
        return modelMapper.map(showResponse, Show.class);
    }

    @Override
    public ShowResponse mapToDto(Show show) {
        return modelMapper.map(show, ShowResponse.class);
    }
}
