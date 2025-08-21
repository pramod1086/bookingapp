package com.pramod.bookingapp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Data
@Getter
@Setter
public class Booking {
    @Id
    @GeneratedValue
    private Long id;


    @ManyToOne
    private Showtime showtime;


    @ManyToMany
    @JoinTable(
            name = "booking_seats",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "seat_id")
    )
    private List<Seat> seat  = new ArrayList<>();

    private String customerName;
    private LocalDateTime bookingTime;

    private String status; // BOOKED, CANCELLED

}
