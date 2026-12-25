
package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.dto.PythonRequestDTO;
import com.unisearch.unisearch_backend.dto.PythonResponseDTO;

public interface IPythonService {

    PythonResponseDTO preprocessText(PythonRequestDTO request);
}
