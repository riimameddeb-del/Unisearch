package com.unisearch.unisearch_backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageService {

    private final Path uploadDirectory;

    public FileStorageService(
            @Value("${file.upload-dir}") String uploadDir) {

        this.uploadDirectory = Paths.get(uploadDir)
                .toAbsolutePath()
                .normalize();
    }

    public String storeFile(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Le fichier est vide.");
        }

        String originalName = file.getOriginalFilename();

        if (originalName == null
                || !originalName.toLowerCase().endsWith(".pdf")) {
            throw new IllegalArgumentException(
                    "Seuls les fichiers PDF sont acceptés.");
        }

        Files.createDirectories(uploadDirectory);

        String fileName = UUID.randomUUID() + ".pdf";

        Path target = uploadDirectory.resolve(fileName).normalize();

        if (!target.startsWith(uploadDirectory)) {
            throw new SecurityException("Chemin de fichier invalide.");
        }

        Files.copy(
                file.getInputStream(),
                target,
                StandardCopyOption.REPLACE_EXISTING
        );

        if (!Files.isRegularFile(target)) {
            throw new IOException("Le fichier PDF n'a pas été enregistré.");
        }

        return target.toAbsolutePath().toString();
    }
}