package com.bfhl.bookmyevent.domain.models;

import com.bfhl.bookmyevent.domain.enums.SeatCategory;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "seats",
uniqueConstraints = @UniqueConstraint(columnNames = {
        "auditorium_id",
        "row_label",
        "seat_number"
}))
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, name = "row_label")
    @JsonProperty("row_label")
    private String rowLabel;

    @Column(nullable = false, name = "seat_number")
    @JsonProperty("seat_number")
    private Integer seatNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @JsonProperty("seat_category")
    private SeatCategory seatCategory;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "auditorium_id", nullable = false)
    private Auditorium auditorium;

}
