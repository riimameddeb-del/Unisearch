package com.unisearch.unisearch_backend.controller;

import com.unisearch.unisearch_backend.dto.PythonResponseDTO;
import com.unisearch.unisearch_backend.entity.Document;
import com.unisearch.unisearch_backend.service.DocumentIndexingService;
import com.unisearch.unisearch_backend.service.FileStorageService;
import com.unisearch.unisearch_backend.service.IDocumentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;

@Controller
public class UploadController {

    private final FileStorageService fileStorageService;
    private final IDocumentService documentService;
    private final DocumentIndexingService documentIndexingService;

    public UploadController(FileStorageService fileStorageService,
                            IDocumentService documentService,
                            DocumentIndexingService documentIndexingService) {
        this.fileStorageService = fileStorageService;
        this.documentService = documentService;
        this.documentIndexingService = documentIndexingService;
    }

    @GetMapping("/upload")
    public String uploadPage() {
        return "upload";
    }

    @PostMapping("/upload")
    public String uploadDocument(
            @RequestParam String title,
            @RequestParam(required = false) String description,
            @RequestParam("file") MultipartFile file,
            Model model) {

        Document document;

        try {
            String filePath = fileStorageService.storeFile(file);

            document = Document.builder()
                    .title(title)
                    .description(description)
                    .filePath(filePath)
                    .uploadDate(LocalDateTime.now())
                    .build();

            documentService.save(document);

        } catch (IOException | IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "upload";
        }

        try {
            PythonResponseDTO response = documentIndexingService
                    .processPdf(document.getFilePath(), document);

            if (response.getTokens() == null || response.getTokens().isEmpty()) {
                model.addAttribute("error",
                        "Document ajouté, mais aucun texte à indexer.");
            } else {
                model.addAttribute("success",
                        "Document ajouté et indexé avec succès !");
            }

        } catch (IOException | RuntimeException e) {
            model.addAttribute("error",
                    "Document ajouté, mais l'indexation a échoué.");
        }

        return "upload";
    }
}