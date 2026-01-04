package com.bfhl.bookmyevent.domain.response;

import lombok.*;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class VenueResponse {
    private UUID id;
    private String name;
    private String city;
    private String address;

}
