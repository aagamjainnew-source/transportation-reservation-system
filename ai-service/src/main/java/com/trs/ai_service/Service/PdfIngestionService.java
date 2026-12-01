
package com.trs.ai_service.Service;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PdfIngestionService {

    private final SimpleVectorStore vectorStore;

    private boolean loaded = false;

    public PdfIngestionService(SimpleVectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public synchronized void loadPdf() {

        if (loaded) {
            return;
        }

        PagePdfDocumentReader reader =
                new PagePdfDocumentReader(
                        new ClassPathResource(
                                "knowledge/railway-policy.pdf"
                        )
                );

        List<Document> documents = reader.get();

        TokenTextSplitter splitter =
                TokenTextSplitter.builder()
                        .withChunkSize(800)
                        .withMinChunkSizeChars(350)
                        .build();

        List<Document> chunks = splitter.apply(documents);

        for (Document chunk : chunks) {
            chunk.getMetadata().put(
                    "source", "railway-policy.pdf"
            );
            chunk.getMetadata().put(
                    "category", "railway-policy"
            );
        }

        vectorStore.add(chunks);

        loaded = true;
    }
}
