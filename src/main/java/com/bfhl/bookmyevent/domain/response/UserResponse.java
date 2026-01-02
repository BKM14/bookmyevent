package com.bfhl.bookmyevent.domain.response;

import com.bfhl.bookmyevent.domain.enums.Role;
import lombok.*;

import java.util.Date;
import java.util.UUID;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserResponse {
    UUID id;
    String fullName;
    String email;
    String mobile;
    Date createdAt;
    Date updatedAt;
    Role role;
    boolean isVerified;
}

