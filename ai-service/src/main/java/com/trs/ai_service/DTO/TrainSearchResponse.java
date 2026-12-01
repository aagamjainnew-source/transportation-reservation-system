
package com.trs.ai_service.DTO;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class TrainSearchResponse {

    private String trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private String departureTime;
    private String arrivalTime;
    private String trainType;
    private String status;
    private Integer delayMinutes;
    private Double distance;
    private Integer totalHalts;
    private Integer durationMinutes;
    private String currentStation;
    private List<RouteStationResponse> previousStations;
    private List<RouteStationResponse> upcomingStations;
}
