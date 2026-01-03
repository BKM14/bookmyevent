package com.bfhl.bookmyevent.mapper.impl.user;

import com.bfhl.bookmyevent.domain.response.UserResponse;
import com.bfhl.bookmyevent.domain.models.User;
import com.bfhl.bookmyevent.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserResponseMapper implements Mapper<User, UserResponse> {

    private final ModelMapper modelMapper;

    public UserResponseMapper(final ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public User mapToEntity(UserResponse userResponse) {
        return modelMapper.map(userResponse, User.class);
    }

    @Override
    public UserResponse mapToDto(User user) {
        return modelMapper.map(user, UserResponse.class);
    }
}
