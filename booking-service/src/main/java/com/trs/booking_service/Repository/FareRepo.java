package com.trs.booking_service.Repository;

import com.trs.booking_service.Model.Fare;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FareRepo extends JpaRepository<Fare, Long> {
    Optional<Fare> findByTrainIdAndTravelClass(Long trainId, String travelClass);
}
