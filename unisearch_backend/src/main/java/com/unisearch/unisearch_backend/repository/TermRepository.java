
package com.unisearch.unisearch_backend.repository;

import com.unisearch.unisearch_backend.entity.Term;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TermRepository extends JpaRepository<Term, Long> {

    Optional<Term> findByValue(String value);

    boolean existsByValue(String value);
}
