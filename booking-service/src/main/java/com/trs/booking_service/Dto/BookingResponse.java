package com.trs.booking_service.Dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BookingResponse {

    private Long bookingId;
    private String pnr;
    private Long trainId;
    private String source;
    private String destination;
    private LocalDate journeyDate;
    private int totalPassengers;
    private String travelClass;
    private double totalFare;
    private String status;
    private LocalDateTime bookingDate;
}