package com.bfhl.bookmyevent.mapper.impl;

import com.bfhl.bookmyevent.domain.dtos.RegisterUserDto;
import com.bfhl.bookmyevent.domain.dtos.UserResponseDto;
import com.bfhl.bookmyevent.domain.models.User;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserRegisterMapper implements Mapper<User, RegisterUserDto> {

    private final ModelMapper modelMapper;

    public UserRegisterMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public User mapToEntity(RegisterUserDto registerUserDto) {
        return modelMapper.map(registerUserDto, User.class);
    }

    @Override
    public RegisterUserDto mapToDto(User user) {
        return modelMapper.map(user, RegisterUserDto.class);
    }
}
