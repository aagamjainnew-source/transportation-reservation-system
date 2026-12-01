
package com.trs.ai_service.Service;

import com.trs.ai_service.DTO.AiResponse;
import com.trs.ai_service.DTO.TrainSearchResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.document.Document;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AiAssistantService {

    private final TrainDataService trainDataService;
    private final ChatClient chatClient;
    private final RetrievalAugmentationAdvisor ragAdvisor;

    public AiAssistantService(
            TrainDataService trainDataService,
            ChatClient chatClient,
            RetrievalAugmentationAdvisor ragAdvisor) {

        this.trainDataService = trainDataService;
        this.chatClient = chatClient;
        this.ragAdvisor = ragAdvisor;
    }

    public AiResponse getAiResponse(
            String source,
            String destination,
            String date,
            String userQuery) {

        try {

            List<TrainSearchResponse> trainData = new ArrayList<>();

            if (source != null && !source.isBlank()
                    && destination != null && !destination.isBlank()
                    && date != null && !date.isBlank()) {

                trainData = trainDataService.getTrainData(
                        source, destination, date
                );

                if (trainData == null) {
                    trainData = new ArrayList<>();
                }
            }

            String prompt = """
                    You are an Indian railway travel assistant.

                    Journey Source: %s
                    Journey Destination: %s
                    Journey Date: %s

                    Train Details: %s

                    User Question: %s

                    Answer in simple Hinglish.
                    Use train details for journey information.
                    Use railway document information for railway rules.
                    Do not make up information.
                    If information is not available, say so clearly.
                    """.formatted(
                    source,
                    destination,
                    date,
                    trainData,
                    userQuery
            );

            ChatClientResponse response = chatClient.prompt()
                    .advisors(ragAdvisor)
                    .user(prompt)
                    .call()
                    .chatClientResponse();

            String answer = response.chatResponse()
                    .getResult()
                    .getOutput()
                    .getText();

            List<String> sources = new ArrayList<>();

            Object context = response.context().get(
                    RetrievalAugmentationAdvisor.DOCUMENT_CONTEXT
            );

            if (context instanceof List<?> documents) {

                for (Object item : documents) {

                    if (item instanceof Document document) {

                        Object sourceName =
                                document.getMetadata().get("source");

                        if (sourceName != null
                                && !sources.contains(sourceName.toString())) {

                            sources.add(sourceName.toString());
                        }
                    }
                }
            }

            return AiResponse.builder()
                    .answer(answer)
                    .sources(sources)
                    .build();

        } catch (Exception ex) {

            throw new RuntimeException(
                    "Unable to generate AI response: " + ex.getMessage(), ex
            );
        }
    }
}
