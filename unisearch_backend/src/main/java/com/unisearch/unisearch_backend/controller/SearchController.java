package com.unisearch.unisearch_backend.controller;

import com.unisearch.unisearch_backend.dto.SearchResultDTO;
import com.unisearch.unisearch_backend.service.IInvertedIndexService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class SearchController {

    private final IInvertedIndexService invertedIndexService;

    public SearchController(
            IInvertedIndexService invertedIndexService) {
        this.invertedIndexService = invertedIndexService;
    }

    @GetMapping("/search")
    public String search(
            @RequestParam(required = false) String query,
            Model model) {

        model.addAttribute("query", query);

        if (query != null && !query.isBlank()) {
            List<SearchResultDTO> results =
                    invertedIndexService.search(query);

            model.addAttribute("results", results);
        }

        return "search";
    }
}