package com.trs.booking_service.Service;

import com.trs.booking_service.Dto.BookingRequest;
import com.trs.booking_service.Dto.BookingResponse;
import com.trs.booking_service.Dto.PassengerDetails;
import com.trs.booking_service.Model.Booking;
import com.trs.booking_service.Model.Fare;
import com.trs.booking_service.Model.Passenger;
import com.trs.booking_service.Repository.BookingRepo;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class BookingService {

    private final BookingRepo bookingRepo;
    private final FareService fareservice;
    private final SeatService seatService;

    public BookingService(BookingRepo bookingRepo,FareService fareservice,SeatService seatService) {
        this.bookingRepo = bookingRepo;
        this.fareservice = fareservice;
        this.seatService = seatService;
    }


    public BookingResponse bookTicket(BookingRequest bookingRequest) {

        if (bookingRequest.getPassengerDetails().size() != bookingRequest.getTotalPassengers()) {
            throw new RuntimeException("Passenger count mismatch");
        }

        seatService.reserveSeats(
                bookingRequest.getTrainId(),
                bookingRequest.getTravelClass(),
                bookingRequest.getTotalPassengers()
        );

        Booking booking = new Booking();
        booking.setPnr(UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        booking.setUserId(bookingRequest.getUserId());
        booking.setTrainId(bookingRequest.getTrainId());
        booking.setSource(bookingRequest.getSource());
        booking.setTravelClass(bookingRequest.getTravelClass());
        booking.setTotalFare(fareservice.calculateFare(
                bookingRequest.getTrainId(),
                bookingRequest.getTravelClass(),
                bookingRequest.getTotalPassengers()
        ));
        booking.setDestination(bookingRequest.getDestination());
        booking.setJourneyDate(bookingRequest.getJourneyDate());
        booking.setTotalPassengers(bookingRequest.getTotalPassengers());
        booking.setStatus("PENDING");
        booking.setBookingDate(LocalDateTime.now());

        List<Passenger> passengers = new ArrayList<>();

        for (PassengerDetails passengerDetails : bookingRequest.getPassengerDetails()) {

            Passenger passenger = new Passenger();

            passenger.setPassengerName(passengerDetails.getPassengerName());
            passenger.setAge(passengerDetails.getAge());
            passenger.setGender(passengerDetails.getGender());

            passenger.setBooking(booking);

            passengers.add(passenger);
        }

        booking.setPassengers(passengers);
        bookingRepo.save(booking);

        BookingResponse bookingResponse = new BookingResponse();

        bookingResponse.setBookingId(booking.getId());
        bookingResponse.setPnr(booking.getPnr());
        bookingResponse.setTrainId(booking.getTrainId());
        bookingResponse.setSource(booking.getSource());
        bookingResponse.setDestination(booking.getDestination());
        bookingResponse.setJourneyDate(booking.getJourneyDate());
        bookingResponse.setTotalPassengers(booking.getTotalPassengers());
        bookingResponse.setTravelClass(booking.getTravelClass());
        bookingResponse.setTotalFare(booking.getTotalFare());
        bookingResponse.setStatus(booking.getStatus());
        bookingResponse.setBookingDate(booking.getBookingDate());

        return bookingResponse;
}

    public void cancelBooking(String pnr) {

        Booking booking = bookingRepo.findByPnr(pnr)
                .orElseThrow(() -> new RuntimeException("Booking Not Found"));

        booking.setStatus("CANCELLED");

        bookingRepo.save(booking);
    }
}
