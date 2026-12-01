package com.trs.train_service.DTO;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@JsonPropertyOrder(
        {
                "trainNumber",
                "trainName",
                "date",
                "source",
                "destination",
                "departureTime",
                "arrivalTime",
                "status",
                "delayMinutes",
                "currentStation",
                "previousStations",
                "upcomingStations"

        }

)
public class TrainSearchResponse2 {

    private String trainNumber;
    private String trainName;
//    private String date;

    private String source;
    private String destination;

    private String departureTime;
    private String arrivalTime;
    private String trainType;

    @JsonIgnore
    private String status;
    @JsonIgnore
    private Integer delayMinutes;
    private Double distance;
    private Integer totalHalts;
    private Integer durationMinutes;
    @JsonIgnore
    private String currentStation;
    @JsonIgnore
    private List<RouteStationResponse> previousStations;
    @JsonIgnore
    private List<RouteStationResponse> upcomingStations;
}
