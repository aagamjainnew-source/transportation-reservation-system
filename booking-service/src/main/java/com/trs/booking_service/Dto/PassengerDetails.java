package com.trs.booking_service.Dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PassengerDetails {

    @NotBlank
    private String passengerName;


    @Min(1)
    private int age;

    @NotBlank
    private String gender;
}