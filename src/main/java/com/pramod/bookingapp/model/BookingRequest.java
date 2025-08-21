package com.pramod.bookingapp.model;

import lombok.Data;

import java.util.List;

@Data
public class BookingRequest {
    private Long showtimeId;
    private List<String> seatNumbers;
    private String customerName;
}
