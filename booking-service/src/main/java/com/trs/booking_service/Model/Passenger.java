package com.trs.booking_service.Model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.trs.booking_service.Model.Booking;

@Entity
@Table(name = "passengers")
@Data
@NoArgsConstructor
public class Passenger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String passengerName;

    @Column(nullable = false)
    private int age;

    @Column(nullable = false)
    private String gender;

    @ManyToOne
    @JoinColumn(name="booking_id")
    private Booking booking;
}