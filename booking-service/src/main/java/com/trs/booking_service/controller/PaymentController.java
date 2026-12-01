package com.trs.booking_service.controller;

import com.trs.booking_service.Model.Payment;
import com.trs.booking_service.Service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/{bookingId}")
    public ResponseEntity<Payment> makePayment(@PathVariable Long bookingId) {

        Payment payment = paymentService.makePayment(bookingId);

        return ResponseEntity.ok(payment);
    }
}