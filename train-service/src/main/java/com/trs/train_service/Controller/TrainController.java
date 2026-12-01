package com.trs.train_service.Controller;
import com.trs.train_service.Client.RailRadarClient;
import com.trs.train_service.DTO.TrainLiveResponse;
import com.trs.train_service.DTO.TrainSearchResponse2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/trains")
public class TrainController {


    @Autowired
    public RailRadarClient railRadarClient;

    @GetMapping("/live")
    public TrainLiveResponse getLiveTrain(@RequestParam String trainNumber) {
        return railRadarClient.getTrainLiveData(trainNumber);
    }

    @GetMapping("/traindetailes")
    public List<TrainSearchResponse2> getTrainInfo(
            @RequestParam String to,
            @RequestParam String from,
            @RequestParam String date) {

        return railRadarClient.getTrainsBetween(from, to, date);
    }
}

