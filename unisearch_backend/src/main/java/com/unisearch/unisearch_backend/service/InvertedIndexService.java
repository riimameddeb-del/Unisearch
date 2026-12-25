package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.dto.PythonResponseDTO;
import com.unisearch.unisearch_backend.entity.Document;
import com.unisearch.unisearch_backend.entity.Term;
import com.unisearch.unisearch_backend.repository.PostingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class InvertedIndexService {

    private final ITermService termService;
    private final IPostingService postingService;
    private final PostingRepository postingRepository;

    public InvertedIndexService(
            ITermService termService,
            IPostingService postingService,
            PostingRepository postingRepository) {

        this.termService = termService;
        this.postingService = postingService;
        this.postingRepository = postingRepository;
    }

    @Transactional
    public void indexDocument(
            Document document,
            PythonResponseDTO response) {

        List<String> tokens = response.getTokens();

        if (tokens == null || tokens.isEmpty()) {
            return;
        }

        Map<String, Integer> frequencies = new HashMap<>();

        for (String token : tokens) {
            frequencies.merge(token, 1, Integer::sum);
        }

        // Supprimer l'ancien index de ce document
        postingRepository.deleteAllByDocumentId(document.getId());

        for (Map.Entry<String, Integer> entry : frequencies.entrySet()) {

            Term term = termService.findOrCreateTerm(entry.getKey());

            postingService.saveOrUpdatePosting(
                    term,
                    document,
                    entry.getValue()
            );
        }
    }
}