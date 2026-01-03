package com.bfhl.bookmyevent.mapper.impl.user;

import com.bfhl.bookmyevent.domain.dtos.user.LoginUserDto;
import com.bfhl.bookmyevent.domain.models.UserLogin;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserLoginMapper implements Mapper<UserLogin, LoginUserDto> {

    private final ModelMapper modelMapper;

    public UserLoginMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public UserLogin mapToEntity(LoginUserDto loginUserDto) {
        return modelMapper.map(loginUserDto, UserLogin.class);
    }

    @Override
    public LoginUserDto mapToDto(UserLogin userLogin) {
        return modelMapper.map(userLogin, LoginUserDto.class);
    }
}
