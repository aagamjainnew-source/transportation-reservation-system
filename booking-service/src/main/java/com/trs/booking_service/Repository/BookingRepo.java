package com.trs.booking_service.Repository;

import com.trs.booking_service.Model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Book;
import java.util.Optional;

@Repository
public interface BookingRepo extends JpaRepository<Booking, Long> {
Optional<Booking> findByPnr(String pnr);
}
