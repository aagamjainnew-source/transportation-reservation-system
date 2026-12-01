package com.trs.train_service.DTO;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonPropertyOrder({
        "stationName",
        "distanceFromSourceKm",
        "arrivalTime",
        "departureTime",
        "delayMinutes"
})

public class RouteStationResponse {

    private String stationName;
    private Double distanceFromSourceKm;
    private String arrivalTime;
    private String departureTime;
    private Integer delayMinutes;
}