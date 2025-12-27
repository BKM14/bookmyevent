package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.UserResponseDto;
import com.bfhl.bookmyevent.domain.models.User;
import com.bfhl.bookmyevent.mapper.impl.UserResponseMapper;
import com.bfhl.bookmyevent.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/users")
public class UserController {

    private final UserService userService;
    private final UserResponseMapper userResponseMapper;

    public UserController(UserService userService, UserResponseMapper userResponseMapper) {
        this.userService = userService;
        this.userResponseMapper = userResponseMapper;
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable("id") UUID id) {
        User response = userService.findUser(id);
        return new ResponseEntity<>(userResponseMapper.mapToDto(response), HttpStatus.FOUND);
    }

}
