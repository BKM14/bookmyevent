package com.bfhl.bookmyevent.service;

import com.bfhl.bookmyevent.domain.dtos.user.UpdateUserDto;
import com.bfhl.bookmyevent.domain.models.User;
import com.bfhl.bookmyevent.exception.user.EmailAlreadyExistsException;
import com.bfhl.bookmyevent.exception.user.MobileAlreadyExistsException;
import com.bfhl.bookmyevent.exception.user.UserNotFoundException;
import com.bfhl.bookmyevent.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User findUser(UUID userId) {
        return userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException(userId));
    }

    @Transactional
    public User updateUser(UUID userId, UpdateUserDto updateUserDto) {
        User existingUser = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException(userId));

        if (updateUserDto.getFullName() != null) existingUser.setFullName(updateUserDto.getFullName());
        if (updateUserDto.getEmail() != null && !updateUserDto.getEmail().equals(existingUser.getEmail())) {
            if (userRepository.findByEmail(updateUserDto.getEmail()).isPresent()) throw new EmailAlreadyExistsException(updateUserDto.getEmail());
            existingUser.setEmail(updateUserDto.getEmail());
        }
        if (updateUserDto.getMobile() != null && !existingUser.getMobile().equals(updateUserDto.getMobile())) {
            if (userRepository.findByMobile(updateUserDto.getMobile()).isPresent()) throw new MobileAlreadyExistsException(updateUserDto.getMobile());
            existingUser.setMobile(updateUserDto.getMobile());
        }

        return existingUser;
    }
}
