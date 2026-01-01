package com.bfhl.bookmyevent.domain.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class VenueResponseDto {

    private UUID id;
    private String name;
    private String city;
    private String address;

}
