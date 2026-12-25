package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.dto.SearchResultDTO;
import com.unisearch.unisearch_backend.entity.Document;

import java.util.List;

public interface IInvertedIndexService {

    List<Document> searchByTerm(String term);

    List<SearchResultDTO> search(String query);
}