package com.trs.booking_service.Service;

import com.trs.booking_service.Model.Fare;
import com.trs.booking_service.Repository.FareRepo;
import org.springframework.stereotype.Service;

@Service
public class FareService {

    FareRepo fareRepo;
    public FareService(FareRepo fareRepo) {
        this.fareRepo = fareRepo;
    }

    public double calculateFare(Long trainId,String travelClass,int totalPassenger) {
                Fare fare=fareRepo.findByTrainIdAndTravelClass(trainId,travelClass)
                        .orElseThrow(()->new RuntimeException("Fare Not Found"));

                Double farePerPassenger=fare.getFarePerPassenger();
        double totalFare = farePerPassenger * totalPassenger;

        return totalFare;
    }


}
