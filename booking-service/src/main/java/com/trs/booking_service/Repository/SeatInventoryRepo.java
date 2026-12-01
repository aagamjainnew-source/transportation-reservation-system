package com.trs.booking_service.Repository;

import com.trs.booking_service.Model.SeatInventory;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SeatInventoryRepo extends JpaRepository<SeatInventory, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<SeatInventory> findByTrainIdAndTravelClass(Long trainId, String travelClass);
}

