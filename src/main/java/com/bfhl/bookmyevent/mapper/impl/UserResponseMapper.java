package com.bfhl.bookmyevent.mapper.impl;

import com.bfhl.bookmyevent.domain.dtos.UserResponseDto;
import com.bfhl.bookmyevent.domain.models.User;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserResponseMapper implements Mapper<User, UserResponseDto> {

    private final ModelMapper modelMapper;

    public UserResponseMapper(final ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public User mapToEntity(UserResponseDto userResponseDto) {
        return modelMapper.map(userResponseDto, User.class);
    }

    @Override
    public UserResponseDto mapToDto(User user) {
        return modelMapper.map(user, UserResponseDto.class);
    }
}
