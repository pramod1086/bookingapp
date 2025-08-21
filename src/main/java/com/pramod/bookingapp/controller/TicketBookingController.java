package com.pramod.bookingapp.controller;

import com.pramod.bookingapp.model.*;
import com.pramod.bookingapp.repo.BookingRepo;
//import com.pramod.bookingapp.repo.ScreenRepository;
import com.pramod.bookingapp.repo.SeatRepository;
import com.pramod.bookingapp.repo.ShowTimeRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor

public class TicketBookingController {
    private final ShowTimeRepository showtimeRepo;
    private final SeatRepository seatRepository;
    private final BookingRepo bookingRepo;
 //   private final ScreenRepository screenRepository;

    @PostMapping(value = "/bookSeat")
    public Booking bookSeats(@RequestBody BookingRequest request){

        Optional<Showtime> show = showtimeRepo.findById(request.getShowtimeId());
        Showtime showtime = null;
        if(show.isPresent()){
            showtime = show.get();


        }else {
            showtime = new Showtime();
            Screen hs = new Screen();
            hs.setName("Screen 1");
            showtime.setScreen(hs);
        }

        List<Seat> seat = seatRepository.findByScreenAndSeatNumberIn(showtime.getScreen(), request.getSeatNumbers());
      //  List<Screen> screens = screenRepository.findByScreenAndSeatNumberIn(showtime.getScreen(), request.getSeatNumbers());


//        if (isAnySeatAlreadyBooked(show, seats)) {
//            throw new IllegalStateException("Some seats are already booked");
//        }

        Booking booking = new Booking();
        booking.setShowtime(showtime);
      //  booking.setSeat(seat);
        booking.setCustomerName(request.getCustomerName());
        booking.setBookingTime(LocalDateTime.now());
        booking.setStatus("BOOKED");

        return bookingRepo.save(booking);
    }
//    public boolean isAnySeatAlreadyBooked(Showtime show, List<Seats> selectedSeats) {
//        List<Long> seatIds = selectedSeats.stream()
//                .map(Seats::getId)
//                .collect(Collectors.toList());
//
//        List<ShowSeat> existing = showSeatRepository
//                .findByShowtimeAndSeatIdInAndStatus(show, seatIds, SeatStatus.BOOKED);
//
//        return !existing.isEmpty(); // At least one seat is already booked
//    }
}
