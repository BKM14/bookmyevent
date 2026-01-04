package com.bfhl.bookmyevent.config;

import com.bfhl.bookmyevent.domain.enums.Role;
import com.bfhl.bookmyevent.domain.models.User;
import com.bfhl.bookmyevent.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializerConfig {

    @Bean
    CommandLineRunner init(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByRole(Role.ADMIN)) {
                User admin = User.builder()
                        .email(System.getenv("BME_ADMIN_EMAIL"))
                        .fullName("ADMIN")
                        .mobile("9876543210")
                        .role(Role.ADMIN)
                        .passwordHash(passwordEncoder.encode(System.getenv("BME_ADMIN_PASSWORD")))
                        .build();

                User bank = User.builder()
                        .email(System.getenv("BME_BANK_EMAIL"))
                        .fullName("BANK")
                        .mobile("9876543212")
                        .role(Role.BANK)
                        .passwordHash(passwordEncoder.encode(System.getenv("BME_BANK_PASSWORD")))
                        .build();


                userRepository.save(admin);
                userRepository.save(bank);
            }
        };

    }

}
