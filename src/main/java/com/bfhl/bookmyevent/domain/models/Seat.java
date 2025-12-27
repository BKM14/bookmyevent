package com.bfhl.bookmyevent.domain.models;

import com.bfhl.bookmyevent.domain.enums.SeatCategory;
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
    private String rowLabel;

    @Column(nullable = false, name = "seat_number")
    private int seatNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatCategory seatCategory;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "auditorium_id", nullable = false)
    private Auditorium auditorium;

}
