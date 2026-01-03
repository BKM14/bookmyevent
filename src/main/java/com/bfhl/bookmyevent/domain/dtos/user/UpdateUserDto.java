package com.bfhl.bookmyevent.domain.dtos.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UpdateUserDto {

    @Size(min = 2)
    private String fullName;

    @Email
    private String email;

    @Pattern(regexp = "^[6-9]\\d{9}$")
    private String mobile;
}
