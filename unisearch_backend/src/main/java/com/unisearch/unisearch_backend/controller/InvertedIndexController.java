package com.unisearch.unisearch_backend.controller;

import com.unisearch.unisearch_backend.dto.SearchResultDTO;
import com.unisearch.unisearch_backend.service.IInvertedIndexService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
public class InvertedIndexController {

    private final IInvertedIndexService invertedIndexService;

    public InvertedIndexController(
            IInvertedIndexService invertedIndexService) {

        this.invertedIndexService = invertedIndexService;
    }

    @GetMapping("/inverted-index")
    public List<SearchResultDTO> search(
            @RequestParam String query) {

        return invertedIndexService.search(query);
    }
}