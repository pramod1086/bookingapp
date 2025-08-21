package com.pramod.bookingapp.repo;

import com.pramod.bookingapp.model.Showtime;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ShowTimeRepository extends CrudRepository<Showtime, Long>
{
    Optional<Showtime> findById(Long showtimeId);

}
