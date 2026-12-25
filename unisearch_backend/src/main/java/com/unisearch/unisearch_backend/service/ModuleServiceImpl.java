package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.entity.Module;
import com.unisearch.unisearch_backend.repository.IModuleRepository;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ModuleServiceImpl implements IModuleService {
    @Autowired
    private final IModuleRepository moduleRepository;

    @Override
    public List<Module> findAll() {
        return moduleRepository.findAll();
    }

    @Override
    public Optional<Module> findById(Long id) {
        return moduleRepository.findById(id);
    }

    @Override
    public Optional<Module> findByCode(String code) {
        return moduleRepository.findByCode(code);
    }

    @Override
    public Module save(Module module) {
        return moduleRepository.save(module);
    }

    @Override
    public void deleteById(Long id) {
        moduleRepository.deleteById(id);
    }
}