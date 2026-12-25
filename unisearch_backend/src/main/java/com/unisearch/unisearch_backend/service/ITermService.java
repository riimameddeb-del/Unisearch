
package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.entity.Term;

public interface ITermService {

    Term findOrCreateTerm(String value);
}
