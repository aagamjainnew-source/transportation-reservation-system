package com.trs.ai_service.Controller;

import com.trs.ai_service.Service.PdfIngestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai/knowledge")
public class PdfIngestionController {

    private final PdfIngestionService pdfIngestionService;

    public PdfIngestionController(PdfIngestionService pdfIngestionService) {
        this.pdfIngestionService = pdfIngestionService;
    }


    @PostMapping("/load")
    public ResponseEntity<String> loadPdf() {

        pdfIngestionService.loadPdf();

        return ResponseEntity.ok("Railway PDF successfully loaded into Vector Store");
    }
}