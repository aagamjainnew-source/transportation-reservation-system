
package com.trs.ai_service.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RouteStationResponse {

    private String stationName;
    private Double distanceFromSourceKm;
    private String arrivalTime;
    private String departureTime;
    private Integer delayMinutes;
}
