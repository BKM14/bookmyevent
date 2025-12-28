package com.bfhl.bookmyevent.repository;

import com.bfhl.bookmyevent.domain.enums.Role;
import com.bfhl.bookmyevent.domain.models.User;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    public Optional<User> findByEmail(String email);

    public Optional<User> findByMobile(@Pattern(regexp = "^[6-9]\\d{9}$") String mobile);

    public boolean existsByRole(Role role);
}
