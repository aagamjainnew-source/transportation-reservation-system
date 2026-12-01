package com.trs.booking_service.Service;

import com.trs.booking_service.Model.Booking;
import com.trs.booking_service.Model.Payment;
import com.trs.booking_service.Repository.BookingRepo;
import com.trs.booking_service.Repository.PaymentRepo;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepo paymentRepo;
    private final BookingRepo bookingRepo;

    public PaymentService(PaymentRepo paymentRepo, BookingRepo bookingRepo) {
        this.paymentRepo = paymentRepo;
        this.bookingRepo = bookingRepo;
    }

    @Transactional
    public Payment makePayment(Long bookingId) {

        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking Not Found"));

        Payment payment = new Payment();

        payment.setBookingId(bookingId);
        payment.setAmount(booking.getTotalFare());
        payment.setPaymentStatus("SUCCESS");
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setPaymentDate(LocalDateTime.now());

        booking.setStatus("CONFIRMED");

        bookingRepo.save(booking);

        return paymentRepo.save(payment);
    }
}