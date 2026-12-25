package com.unisearch.unisearch_backend.controller;

import com.unisearch.unisearch_backend.dto.PythonResponseDTO;
import com.unisearch.unisearch_backend.entity.Document;
import com.unisearch.unisearch_backend.repository.IDocumentRepository;
import com.unisearch.unisearch_backend.service.DocumentIndexingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/documents")
public class DocumentIndexingController {

    private final DocumentIndexingService documentIndexingService;
    private final IDocumentRepository idocumentRepository;

    public DocumentIndexingController(
            DocumentIndexingService documentIndexingService,
            IDocumentRepository idocumentRepository) {

        this.documentIndexingService = documentIndexingService;
        this.idocumentRepository = idocumentRepository;
    }

    @PostMapping("/{id}/process")
    public ResponseEntity<PythonResponseDTO> processPdf(
            @PathVariable Long id) throws IOException {
        System.out.println(">>> INDEXATION DU DOCUMENT DEMANDEE : " + id);
        Document document = idocumentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Document introuvable"));

        PythonResponseDTO result =
                documentIndexingService.processPdf(
                        document.getFilePath(),
                        document
                );

        return ResponseEntity.ok(result);
    }
}