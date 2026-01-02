package com.bfhl.bookmyevent.domain.models;

import com.bfhl.bookmyevent.domain.enums.Genre;
import com.bfhl.bookmyevent.domain.enums.Language;
import com.bfhl.bookmyevent.domain.enums.Rating;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Table(name = "events")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Genre genre;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Language language;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Rating rating;

    @Column(nullable = false)
    private Integer durationMinutes;

}
