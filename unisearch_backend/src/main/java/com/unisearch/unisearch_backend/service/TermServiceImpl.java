
package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.entity.Term;
import com.unisearch.unisearch_backend.repository.TermRepository;
import org.springframework.stereotype.Service;

@Service
public class TermServiceImpl implements ITermService {

    private final TermRepository termRepository;

    public TermServiceImpl(TermRepository termRepository) {
        this.termRepository = termRepository;
    }

    @Override
    public Term findOrCreateTerm(String value) {

        return termRepository.findByValue(value)
                .orElseGet(() -> {
                    Term term = Term.builder()
                            .value(value)
                            .build();

                    return termRepository.save(term);
                });
    }
}
