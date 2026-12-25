package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.entity.Category;
import java.util.List;
import java.util.Optional;

public interface ICategoryService {

    List<Category> findAll();

    Optional<Category> findById(Long id);

    Optional<Category> findByName(String name);

    Category save(Category category);

    void deleteById(Long id);
}