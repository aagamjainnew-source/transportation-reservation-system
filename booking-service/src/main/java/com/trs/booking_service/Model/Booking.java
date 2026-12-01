
package com.trs.booking_service.Model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String pnr;


    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long trainId;

    @Column(nullable = false)
    private String source;

    @Column(nullable = false)
    private String destination;

    @Column(nullable = false)
    private LocalDate journeyDate;

    @Column(nullable = false)
    private int totalPassengers;

    @Column(nullable = false)
    private double totalFare;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private String travelClass;

    @Column(nullable = false)
    private LocalDateTime bookingDate;

    @OneToMany( mappedBy = "booking",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Passenger> passengers = new ArrayList<>();

}