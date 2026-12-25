package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.entity.Document;
import java.util.List;
import java.util.Optional;

public interface IDocumentService {

    List<Document> findAll();

    Optional<Document> findById(Long id);

    List<Document> findByTitle(String title);

    List<Document> findByModuleId(Long moduleId);

    List<Document> findByCategoryId(Long categoryId);

    List<Document> findByUploadedById(Long userId);

    Document save(Document document);

    void deleteById(Long id);
}