
package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.entity.AppUser;

import java.util.List;
import java.util.Optional;

public interface IAppUserService {

    List<AppUser> findAll();

    Optional<AppUser> findById(Long id);

    Optional<AppUser> findByUsername(String username);

    AppUser save(AppUser user);

    void deleteById(Long id);

    Optional<Object> findByEmail(String email);
}

