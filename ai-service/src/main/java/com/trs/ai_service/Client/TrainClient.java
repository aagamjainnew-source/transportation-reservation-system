
package com.trs.ai_service.Client;

import com.trs.ai_service.DTO.TrainSearchResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "train-service")
public interface TrainClient {

    @GetMapping("/api/trains/traindetailes")
    List<TrainSearchResponse> searchTrain(
            @RequestParam("to") String to,
            @RequestParam("from") String from,
            @RequestParam("date") String date
    );
}
