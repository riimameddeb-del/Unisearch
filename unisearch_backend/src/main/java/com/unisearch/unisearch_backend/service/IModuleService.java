package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.entity.Module;
import java.util.List;
import java.util.Optional;

public interface IModuleService {

    List<Module> findAll();

    Optional<Module> findById(Long id);

    Optional<Module> findByCode(String code);

    Module save(Module module);

    void deleteById(Long id);
}