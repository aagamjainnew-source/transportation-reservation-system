
package com.trs.train_service.Client;

import com.trs.train_service.DTO.TrainLiveResponse;
import com.trs.train_service.DTO.RouteStationResponse;

import com.trs.train_service.DTO.TrainSearchResponse2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import tools.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class RailRadarClient {

    private final WebClient webClient;

    @Value("${railradar.api-key}")
    private String apiKey;

    public RailRadarClient(WebClient webClient) {
        this.webClient = webClient;
    }


    // 1. LIVE TRAIN STATUS


    public TrainLiveResponse getTrainLiveData(String trainNumber) {

        JsonNode response = webClient.get()
                .uri("https://api.railradar.in/v1/trains/{number}/live",
                        trainNumber)
                .header("Authorization", "Bearer " + apiKey)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();

        JsonNode data = response.path("data");

        JsonNode train = data.path("train");
        JsonNode location = data.path("currentLocation");
        JsonNode route = data.path("route");

        int currentSequence = location.path("sequence").asInt(-1);

        String currentStation =
                location.path("stationName").asText(null);

        List<RouteStationResponse> previousStations = new ArrayList<>();
        List<RouteStationResponse> upcomingStations = new ArrayList<>();

        // Read previous and upcoming stations
        for (JsonNode stop : route) {

            int sequence = stop.path("sequence").asInt(-1);

            RouteStationResponse station =
                    RouteStationResponse.builder()
                            .stationName(stop.path("stationName").asText())
                            .distanceFromSourceKm(
                                    stop.path("distance").asDouble())
                            .arrivalTime(
                                    stop.path("scheduledArrival").asText(null))
                            .departureTime(
                                    stop.path("scheduledDeparture").asText(null))
                            .delayMinutes(
                                    stop.path("delayMinutes").asInt())
                            .build();

            if (currentSequence != -1 && sequence < currentSequence) {
                previousStations.add(station);
            } else if (currentSequence != -1
                    && sequence > currentSequence) {
                upcomingStations.add(station);
            }
        }

        return TrainLiveResponse.builder()
                .trainNumber(trainNumber)
                .trainName(train.path("name").asText())
                .source(train.path("source").path("name").asText())
                .destination(train.path("destination").path("name").asText())
                .status(data.path("status").asText(null))
                .currentStation(currentStation)
                .delayMinutes(data.path("delayMinutes").asInt())
                .previousStations(previousStations)
                .upcomingStations(upcomingStations)
                .build();
    }



    // 2. FROM-TO TRAIN SEARCH


    public List<TrainSearchResponse2> getTrainsBetween(
            String from, String to, String date) {

        String url = "https://api.railradar.in/v1/trains/between/"
                + from + "/" + to + "?date=" + date;

        // Only ONE external API call
        JsonNode response = webClient.get()
                .uri(url)
                .header("Authorization", "Bearer " + apiKey)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();

        List<TrainSearchResponse2> trainList = new ArrayList<>();

        if (response == null || !response.path("success").asBoolean()) {
            return trainList;
        }

        JsonNode trains = response.path("data").path("trains");

        for (JsonNode item : trains) {

            JsonNode train = item.path("train");
            JsonNode source = item.path("from");
            JsonNode destination = item.path("to");

            TrainSearchResponse2 result = TrainSearchResponse2.builder()
                    .trainNumber(train.path("number").asText())
                    .trainName(train.path("name").asText())
                    .trainType(train.path("type").asText())
                    .source(source.path("name").asText())
                    .destination(destination.path("name").asText())
                    .departureTime(source.path("departure").asText())
                    .arrivalTime(destination.path("arrival").asText())
                    .distance(item.path("distance").asDouble())
                    .durationMinutes(item.path("duration").asInt())
                    .totalHalts(item.path("totalHaltsBetween").asInt())
                    .build();

            trainList.add(result);
        }

        return trainList;
    }
}
