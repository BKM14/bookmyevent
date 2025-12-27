package com.bfhl.bookmyevent.domain.dtos;

import com.bfhl.bookmyevent.domain.enums.Role;
import lombok.*;

import java.util.Date;
import java.util.UUID;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserResponseDto {
    UUID id;
    String fullName;
    String email;
    String mobile;
    Date createdAt;
    Date updatedAt;
    Role role;
    boolean isVerified;
}

