package com.trs.train_service.DTO;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
@JsonPropertyOrder({
        "trainNumber",
        "trainName",
        "source",
        "destination",
        "status",
        "currentStation",
        "delayMinutes",
        "previousStations",
        "upcomingStations"
})

public class TrainLiveResponse {

    private String trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private String status;
    private String currentStation;
    private Integer delayMinutes;
    private List<RouteStationResponse> previousStations;
    private List<RouteStationResponse> upcomingStations;
}