
package com.trs.ai_service.Service;

import com.trs.ai_service.Client.TrainClient;
import com.trs.ai_service.DTO.TrainSearchResponse;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainDataService {

    private final TrainClient trainClient;

    public TrainDataService(TrainClient trainClient) {
        this.trainClient = trainClient;
    }

    // Fetch train data with Circuit Breaker
    @CircuitBreaker(
            name = "trainServiceCB",
            fallbackMethod = "trainFallback"
    )
    public List<TrainSearchResponse> getTrainData(
            String source,
            String destination,
            String date) {

        return trainClient.searchTrain(
                destination,
                source,
                date
        );
    }

    // Fallback method
    public List<TrainSearchResponse> trainFallback(
            String source,
            String destination,
            String date,
            Throwable throwable) {

        return null;
    }
}
