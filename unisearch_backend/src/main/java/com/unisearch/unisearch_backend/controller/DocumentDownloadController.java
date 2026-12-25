package com.unisearch.unisearch_backend.controller;

import com.unisearch.unisearch_backend.entity.Document;
import com.unisearch.unisearch_backend.repository.IDocumentRepository;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
public class DocumentDownloadController {

    private final IDocumentRepository idocumentRepository;

    public DocumentDownloadController(
            IDocumentRepository idocumentRepository) {
        this.idocumentRepository = idocumentRepository;
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> download(
            @PathVariable Long id) throws Exception {

        Document document = idocumentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Document introuvable"));

        Path root = Paths.get("uploads/documents")
                .toAbsolutePath()
                .normalize();

        Path filePath = Paths.get(document.getFilePath())
                .toAbsolutePath()
                .normalize();

        if (!filePath.startsWith(root)
                || !Files.isRegularFile(filePath)) {
            return ResponseEntity.notFound().build();
        }

        Resource resource = new UrlResource(filePath.toUri());

        String title = document.getTitle() == null || document.getTitle().isBlank()
                ? "document"
                : document.getTitle().replaceAll("[\\\\/:*?\"<>|\\r\\n]", "_");

        ContentDisposition disposition = ContentDisposition.attachment()
                .filename(title + ".pdf", StandardCharsets.UTF_8)
                .build();

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition.toString())
                .body(resource);
    }
}