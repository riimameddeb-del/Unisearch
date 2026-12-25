
package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.dto.PythonRequestDTO;
import com.unisearch.unisearch_backend.dto.PythonResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class PythonServiceImpl implements IPythonService {

    private final RestClient restClient;

    public PythonServiceImpl(
            @Value("${python.service.url}") String pythonServiceUrl) {

        this.restClient = RestClient.builder()
                .baseUrl(pythonServiceUrl)
                .build();
    }

    @Override
    public PythonResponseDTO preprocessText(PythonRequestDTO request) {

        return restClient.post()
                .uri("/api/preprocess")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(PythonResponseDTO.class);
    }
}
