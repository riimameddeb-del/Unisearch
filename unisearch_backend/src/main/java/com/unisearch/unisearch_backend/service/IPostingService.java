package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.entity.Document;
import com.unisearch.unisearch_backend.entity.Term;

public interface IPostingService {

    void saveOrUpdatePosting(
            Term term,
            Document document,
            Integer frequency
    );
}
