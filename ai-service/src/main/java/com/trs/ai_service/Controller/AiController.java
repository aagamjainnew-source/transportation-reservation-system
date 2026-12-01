
package com.trs.ai_service.Controller;

import com.trs.ai_service.DTO.AiRequest;
import com.trs.ai_service.DTO.AiResponse;
import com.trs.ai_service.Service.AiAssistantService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiAssistantService aiAssistantService;

    @PostMapping("/ask")
    public ResponseEntity<AiResponse> askAi(
            @Valid @RequestBody AiRequest request) {

        AiResponse response = aiAssistantService.getAiResponse(
                request.getSource(),
                request.getDestination(),
                request.getDate(),
                request.getQuery()
        );

        return ResponseEntity.ok(response);
    }
}
