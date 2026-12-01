package com.trs.booking_service.Service;
import com.trs.booking_service.Model.SeatInventory;
import com.trs.booking_service.Repository.SeatInventoryRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SeatService {

    private final SeatInventoryRepo seatInventoryRepo;

    public SeatService(SeatInventoryRepo seatInventoryRepo) {
        this.seatInventoryRepo = seatInventoryRepo;
    }

    @Transactional
    public void reserveSeats(Long trainId, String travelClass, int totalPassengers) {

        SeatInventory seatInventory = seatInventoryRepo
                .findByTrainIdAndTravelClass(trainId, travelClass)
                .orElseThrow(() -> new RuntimeException("Seat Inventory Not Found"));

        if (seatInventory.getAvailableSeats() < totalPassengers) {
            throw new RuntimeException("Not Enough Seats Available");
        }

        seatInventory.setAvailableSeats(
                seatInventory.getAvailableSeats() - seatInventory.getTotalSeats()
        );

        seatInventoryRepo.save(seatInventory);
    }
}