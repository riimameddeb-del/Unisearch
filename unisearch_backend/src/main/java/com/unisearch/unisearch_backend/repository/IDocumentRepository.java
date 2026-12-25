
package com.unisearch.unisearch_backend.repository;

import com.unisearch.unisearch_backend.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface IDocumentRepository extends JpaRepository<Document, Long> {

    List<Document> findByTitleContainingIgnoreCase(String title);

    List<Document> findByModuleId(Long moduleId);

    List<Document> findByCategoryId(Long categoryId);

    List<Document> findByUploadedById(Long userId);
}
