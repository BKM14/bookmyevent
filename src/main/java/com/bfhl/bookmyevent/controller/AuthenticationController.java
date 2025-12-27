package com.bfhl.bookmyevent.controller;

import com.bfhl.bookmyevent.domain.dtos.LoginUserDto;
import com.bfhl.bookmyevent.domain.dtos.RegisterUserDto;
import com.bfhl.bookmyevent.domain.dtos.UserResponseDto;
import com.bfhl.bookmyevent.domain.models.User;
import com.bfhl.bookmyevent.domain.response.LoginResponse;
import com.bfhl.bookmyevent.mapper.impl.UserLoginMapper;
import com.bfhl.bookmyevent.mapper.impl.UserRegisterMapper;
import com.bfhl.bookmyevent.mapper.impl.UserResponseMapper;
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
    public ResponseEntity<UserResponseDto> register(@Valid @RequestBody RegisterUserDto registerUserDto) {
        User user = userRegisterMapper.mapToEntity(registerUserDto);
        User savedUser = authenticationService.registerUser(user, registerUserDto.getPassword());
        System.out.println(savedUser);
        System.out.println(userResponseMapper.mapToDto(savedUser).toString());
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
