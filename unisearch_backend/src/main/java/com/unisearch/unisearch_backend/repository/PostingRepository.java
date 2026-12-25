package com.unisearch.unisearch_backend.repository;

import com.unisearch.unisearch_backend.entity.Document;
import com.unisearch.unisearch_backend.entity.Posting;
import com.unisearch.unisearch_backend.entity.Term;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PostingRepository extends JpaRepository<Posting, Long> {

    List<Posting> findByTerm_Id(Long termId);

    List<Posting> findByDocument_Id(Long documentId);

    List<Posting> findByTerm_Value(String value);

    Optional<Posting> findByTermAndDocument(Term term, Document document);

    @Modifying
    @Query("DELETE FROM Posting p WHERE p.document.id = :documentId")
    void deleteAllByDocumentId(@Param("documentId") Long documentId);

    @Query("SELECT COUNT(DISTINCT p.document.id) FROM Posting p")
    long countIndexedDocuments();

    @Query("SELECT COUNT(DISTINCT p.term.id) FROM Posting p")
    long countIndexedTerms();
}