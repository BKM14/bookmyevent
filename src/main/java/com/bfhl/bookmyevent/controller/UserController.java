package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.user.UpdateUserDto;
import com.bfhl.bookmyevent.domain.response.UserResponse;
import com.bfhl.bookmyevent.domain.models.User;
import com.bfhl.bookmyevent.mapper.impl.user.UserResponseMapper;
import com.bfhl.bookmyevent.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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
    public ResponseEntity<UserResponse> getUserById(@PathVariable("id") UUID id) {
        User response = userService.findUser(id);
        return new ResponseEntity<>(userResponseMapper.mapToDto(response), HttpStatus.FOUND);
    }

    @PatchMapping("/update")
    public ResponseEntity<UserResponse> partialUpdate(@AuthenticationPrincipal User user, @Valid  @RequestBody UpdateUserDto updateUserDto) {
        User updatedUser = userService.updateUser(user.getId(), updateUserDto);
        return ResponseEntity.status(HttpStatus.OK).body(userResponseMapper.mapToDto(updatedUser));
    }

}
