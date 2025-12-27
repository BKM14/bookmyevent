package com.bfhl.bookmyevent.service;

import com.bfhl.bookmyevent.domain.models.User;
import com.bfhl.bookmyevent.exception.user.UserNotFoundException;
import com.bfhl.bookmyevent.repository.UserRepository;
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

}
