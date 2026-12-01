
package com.trs.ai_service.Configuration;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.SimpleVectorStore;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {

        return builder
                .defaultSystem("""
                        You are an expert Indian railway travel assistant.
                        Answer users in simple Hinglish.
                        Give accurate answers using available train data.
                        Never invent train details or railway policies.
                        """)
                .defaultOptions(
                        GoogleGenAiChatOptions.builder()
                                .temperature(0.7)
                                .model("gemini-3.8-flash")
                )
                .build();
    }

    @Bean
    public SimpleVectorStore simpleVectorStore(
            EmbeddingModel embeddingModel) {

        return SimpleVectorStore.builder(embeddingModel).build();
    }

    @Bean
    public RetrievalAugmentationAdvisor ragAdvisor(
            SimpleVectorStore vectorStore) {

        return RetrievalAugmentationAdvisor.builder()
                .documentRetriever(
                        VectorStoreDocumentRetriever.builder()
                                .vectorStore(vectorStore)
                                .topK(5)
                                .similarityThreshold(0.50)
                                .build()
                )
                .queryAugmenter(
                        ContextualQueryAugmenter.builder()
                                .allowEmptyContext(true)
                                .build()
                )
                .build();
    }
}
