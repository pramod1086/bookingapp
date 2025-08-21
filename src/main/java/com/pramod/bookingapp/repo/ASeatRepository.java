//package com.pramod.bookingapp.repo;
//
//import com.pramod.bookingapp.model.Screen;
//import com.pramod.bookingapp.model.Seat;
//import com.pramod.bookingapp.model.Showtime;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//
//import java.util.List;
//
//public interface ASeatRepository extends JpaRepository<Showtime, String>
//{
//    @Query("SELECT seat FROM Seat seat WHERE seat.screen = :screen AND seat.seatNumber IN :seatNumbers")
//
//    List<Seat> findByScreenAndSeatNumberIn(Screen screen, List<String> seatNumbers);
//    //    List<Showtime> findBySeat_SeatNumber(String seatNumber);
//
////    List<ShowSeat> findByShowtimeAndSeat_SeatNumberIn(Showtime showtime, List<String> seatNumbers);
//
//}
