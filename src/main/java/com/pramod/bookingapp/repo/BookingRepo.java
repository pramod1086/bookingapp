package com.pramod.bookingapp.repo;

import com.pramod.bookingapp.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface BookingRepo extends CrudRepository<Booking,Long> {
    Booking save(Booking booking);
}
