package com.pramod.bookingapp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Data
@Entity
@Getter
@Setter
public class Seat {

    @Id
//    @GeneratedValue
    private Long id;
    private String seatNumber;
    private String seatType;

    @ManyToOne
    @JoinColumn(name="id", nullable=false)
    private Screen screen;


}
