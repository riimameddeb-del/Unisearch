package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.dto.PythonRequestDTO;
import com.unisearch.unisearch_backend.dto.PythonResponseDTO;
import com.unisearch.unisearch_backend.entity.Document;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class DocumentIndexingService {

    private final PdfExtractionService pdfExtractionService;
    private final IPythonService pythonService;
    private final InvertedIndexService invertedIndexService;

    public DocumentIndexingService(
            PdfExtractionService pdfExtractionService,
            IPythonService pythonService,
            InvertedIndexService invertedIndexService) {

        this.pdfExtractionService = pdfExtractionService;
        this.pythonService = pythonService;
        this.invertedIndexService = invertedIndexService;
    }

    public PythonResponseDTO processPdf(
            String filePath,
            Document document) throws IOException {

        // 1. Extraire le texte du PDF
        String extractedText =
                pdfExtractionService.extractText(filePath);

        // 2. Envoyer le texte à Python
        PythonRequestDTO request =
                new PythonRequestDTO(extractedText);

        PythonResponseDTO response =
                pythonService.preprocessText(request);

        // 3. Enregistrer les termes dans l'index inversé
        invertedIndexService.indexDocument(document, response);

        return response;
    }
}