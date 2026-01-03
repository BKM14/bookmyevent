package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.user.LoginUserDto;
import com.bfhl.bookmyevent.domain.dtos.user.RegisterUserDto;
import com.bfhl.bookmyevent.domain.response.UserResponse;
import com.bfhl.bookmyevent.domain.models.User;
import com.bfhl.bookmyevent.domain.response.LoginResponse;
import com.bfhl.bookmyevent.mapper.impl.user.UserLoginMapper;
import com.bfhl.bookmyevent.mapper.impl.user.UserRegisterMapper;
import com.bfhl.bookmyevent.mapper.impl.user.UserResponseMapper;
import com.bfhl.bookmyevent.service.AuthenticationService;
import com.bfhl.bookmyevent.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/auth")
public class AuthenticationController {

    private final JwtService jwtService;
    private final AuthenticationService authenticationService;
    private final UserRegisterMapper userRegisterMapper;
    private final UserResponseMapper userResponseMapper;
    private final UserLoginMapper userLoginMapper;

    public AuthenticationController(JwtService jwtService, AuthenticationService authenticationService, UserRegisterMapper userRegisterMapper, UserResponseMapper userResponseMapper, UserLoginMapper userLoginMapper) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
        this.userRegisterMapper = userRegisterMapper;
        this.userResponseMapper = userResponseMapper;
        this.userLoginMapper = userLoginMapper;
    }

    @PostMapping(path = "/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterUserDto registerUserDto) {
        User user = userRegisterMapper.mapToEntity(registerUserDto);
        User savedUser = authenticationService.registerUser(user, registerUserDto.getPassword());
        
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userResponseMapper.mapToDto(savedUser));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticate(@Valid @RequestBody LoginUserDto loginUserDto) {
        User authenticatedUser = authenticationService.authenticate(userLoginMapper.mapToEntity(loginUserDto));
        String jwtToken = jwtService.generateToken(authenticatedUser);

        LoginResponse loginResponse = LoginResponse
                .builder()
                .jwtToken(jwtToken)
                .expiresIn(jwtService.getExpirationTime())
                .build();

        return ResponseEntity.ok(loginResponse);
    }

}
