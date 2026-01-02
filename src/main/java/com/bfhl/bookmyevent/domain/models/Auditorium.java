package com.bfhl.bookmyevent.domain.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Table(name = "auditoriums",
uniqueConstraints = {
        @UniqueConstraint(columnNames = {"venue_id", "name"})
})
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Auditorium {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "venue_id", nullable = false)
    private Venue venue;

    @Column(nullable = false)
    private Integer totalSeats;
}
