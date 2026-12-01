package com.trs.booking_service.controller;


import com.trs.booking_service.Dto.BookingRequest;
import com.trs.booking_service.Dto.BookingResponse;
import com.trs.booking_service.Model.Passenger;
import com.trs.booking_service.Service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/booking")
public class BookingController {

    @Autowired
   private final BookingService bookingService;
    public BookingController(BookingService bookingService){
        this.bookingService=bookingService;
    }

    @PostMapping
    ResponseEntity<BookingResponse> booking(@Valid @RequestBody BookingRequest bookingRequest){
        return ResponseEntity.ok(bookingService.bookTicket(bookingRequest));
    }

    @PutMapping("/cancel/{pnr}")
    public ResponseEntity<String> cancelBooking(@PathVariable String pnr) {

        bookingService.cancelBooking(pnr);

        return ResponseEntity.ok("Booking Cancelled Successfully");
    }

}
