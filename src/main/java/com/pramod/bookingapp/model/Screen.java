package com.pramod.bookingapp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Getter
@Setter
public class Screen {
    @Id
    @GeneratedValue

    private long id;
    private String name;
    private String location;

    @ManyToOne
    private Theater theater;

    @OneToMany(mappedBy = "screen" )
    private List<Seat> seat = new ArrayList();

}
