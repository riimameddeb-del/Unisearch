package com.unisearch.unisearch_backend.dto;

public record IndexStatisticsDTO(
        long totalDocuments,
        long indexedDocuments,
        long uniqueTerms,
        long totalPostings) {
}