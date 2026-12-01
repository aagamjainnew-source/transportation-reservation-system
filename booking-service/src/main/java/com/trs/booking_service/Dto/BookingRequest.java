package com.trs.booking_service.Dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class BookingRequest {

    @NotNull
    private Long userId;

    @NotNull
    private Long trainId;

    @NotBlank
    private String source;

    @NotBlank
    private String destination;

    @NotNull
    @FutureOrPresent
    private LocalDate journeyDate;

    @Min(1)
    private int totalPassengers;

    @NotEmpty
    @Valid
    private List<PassengerDetails> passengerDetails;

    @NotBlank
    private String travelClass;
}