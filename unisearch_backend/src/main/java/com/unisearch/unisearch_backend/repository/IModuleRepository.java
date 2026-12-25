
package com.unisearch.unisearch_backend.repository;

import com.unisearch.unisearch_backend.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface IModuleRepository extends JpaRepository<Module, Long> {

    Optional<Module> findByCode(String code);

    boolean existsByCode(String code);
}
