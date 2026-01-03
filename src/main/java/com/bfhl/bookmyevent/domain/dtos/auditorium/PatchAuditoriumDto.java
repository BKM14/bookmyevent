package com.bfhl.bookmyevent.domain.dtos.auditorium;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PatchAuditoriumDto {
    private String name;
    private Integer totalSeats;
}
