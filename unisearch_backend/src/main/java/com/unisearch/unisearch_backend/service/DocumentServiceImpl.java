package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.entity.Document;
import com.unisearch.unisearch_backend.repository.IDocumentRepository;
import com.unisearch.unisearch_backend.repository.PostingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements IDocumentService {

    private final IDocumentRepository documentRepository;
    private final PostingRepository postingRepository;

    @Override
    public List<Document> findAll() {
        return documentRepository.findAll();
    }

    @Override
    public Optional<Document> findById(Long id) {
        return documentRepository.findById(id);
    }

    @Override
    public List<Document> findByTitle(String title) {
        return documentRepository.findByTitleContainingIgnoreCase(title);
    }

    @Override
    public List<Document> findByModuleId(Long moduleId) {
        return documentRepository.findByModuleId(moduleId);
    }

    @Override
    public List<Document> findByCategoryId(Long categoryId) {
        return documentRepository.findByCategoryId(categoryId);
    }

    @Override
    public List<Document> findByUploadedById(Long userId) {
        return documentRepository.findByUploadedById(userId);
    }

    @Override
    public Document save(Document document) {
        return documentRepository.save(document);
    }

    // Supprime les postings, la ligne en base puis le PDF
    @Override
    @Transactional
    public void deleteById(Long id) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document introuvable"));

        postingRepository.deleteAllByDocumentId(id);
        documentRepository.delete(document);
        documentRepository.flush();

        Path root = Path.of("uploads/documents").toAbsolutePath().normalize();
        Path file = Path.of(document.getFilePath()).toAbsolutePath().normalize();

        try {
            if (file.startsWith(root)) {
                Files.deleteIfExists(file);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}