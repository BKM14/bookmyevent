package com.bfhl.bookmyevent.domain.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Table(name = "seat_bookings", uniqueConstraints = @UniqueConstraint(columnNames = {
        "booking_id",
        "show_seat_id"
}))
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BookedSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "show_seat_id", nullable = false)
    private ShowSeat showSeat;

}
