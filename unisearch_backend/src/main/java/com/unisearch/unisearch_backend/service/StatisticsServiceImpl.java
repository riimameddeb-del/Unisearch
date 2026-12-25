package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.dto.IndexStatisticsDTO;
import com.unisearch.unisearch_backend.repository.IDocumentRepository;
import com.unisearch.unisearch_backend.repository.PostingRepository;
import org.springframework.stereotype.Service;

@Service
public class StatisticsServiceImpl implements IStatisticsService {

    private final IDocumentRepository documentRepository;
    private final PostingRepository postingRepository;

    public StatisticsServiceImpl(
            IDocumentRepository documentRepository,
            PostingRepository postingRepository) {
        this.documentRepository = documentRepository;
        this.postingRepository = postingRepository;
    }

    @Override
    public IndexStatisticsDTO getStatistics() {
        return new IndexStatisticsDTO(
                documentRepository.count(),
                postingRepository.countIndexedDocuments(),
                postingRepository.countIndexedTerms(),
                postingRepository.count()
        );
    }
}