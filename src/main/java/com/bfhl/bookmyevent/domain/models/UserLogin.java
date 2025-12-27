package com.bfhl.bookmyevent.domain.models;

import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserLogin {
    private String email;
    private String password;
}
