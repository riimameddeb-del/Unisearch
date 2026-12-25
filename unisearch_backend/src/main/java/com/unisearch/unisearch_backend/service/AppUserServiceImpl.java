package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.entity.AppUser;
import com.unisearch.unisearch_backend.repository.IAppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AppUserServiceImpl implements IAppUserService {

    private final IAppUserRepository appUserRepository;

    @Override
    public List<AppUser> findAll() {
        return appUserRepository.findAll();
    }

    @Override
    public Optional<AppUser> findById(Long id) {
        return appUserRepository.findById(id);
    }

    @Override
    public Optional<AppUser> findByUsername(String username) {
        return appUserRepository.findByUsername(username);
    }

    @Override
    public AppUser save(AppUser user) {
        return appUserRepository.save(user);
    }

    @Override
    public void deleteById(Long id) {
        appUserRepository.deleteById(id);
    }

    @Override
    public Optional<Object> findByEmail(String email) {
        return appUserRepository.findAll()
                .stream()
                .filter(u -> u.getEmail() != null
                        && u.getEmail().equalsIgnoreCase(email))
                .<Object>map(u -> u)
                .findFirst();
    }
}