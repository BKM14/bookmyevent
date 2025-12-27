package com.bfhl.bookmyevent.service;

import com.bfhl.bookmyevent.domain.enums.Role;
import com.bfhl.bookmyevent.domain.models.User;
import com.bfhl.bookmyevent.domain.models.UserLogin;
import com.bfhl.bookmyevent.exception.user.EmailAlreadyExistsException;
import com.bfhl.bookmyevent.exception.user.EmailNotFoundException;
import com.bfhl.bookmyevent.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public User registerUser(User user, String rawPassword) {
        Optional<User> existing = userRepository.findByEmail(user.getEmail());
        if (existing.isPresent()) {
            throw new EmailAlreadyExistsException(user.getEmail());
        }

        user.setRole(Role.USER);
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        return userRepository.save(user);
    }

    public User authenticate(UserLogin userLogin) {
        User user = userRepository.findByEmail(userLogin.getEmail()).orElseThrow(() -> new EmailNotFoundException(userLogin.getEmail()));
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                user.getId().toString(),
                userLogin.getPassword()
        ));
        return user;
    }

}
