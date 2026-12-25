package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.entity.Document;
import com.unisearch.unisearch_backend.entity.Posting;
import com.unisearch.unisearch_backend.entity.Term;
import com.unisearch.unisearch_backend.repository.PostingRepository;
import org.springframework.stereotype.Service;

@Service
public class PostingServiceImpl implements IPostingService {

    private final PostingRepository postingRepository;

    public PostingServiceImpl(PostingRepository postingRepository) {
        this.postingRepository = postingRepository;
    }

    @Override
    public void saveOrUpdatePosting(
            Term term,
            Document document,
            Integer frequency) {

        Posting posting = postingRepository
                .findByTermAndDocument(term, document)
                .orElseGet(() -> Posting.builder()
                        .term(term)
                        .document(document)
                        .build());

        posting.setFrequency(frequency);

        postingRepository.save(posting);
    }
}