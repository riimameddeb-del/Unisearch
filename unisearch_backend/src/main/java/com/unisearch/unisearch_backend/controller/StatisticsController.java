package com.unisearch.unisearch_backend.controller;

import com.unisearch.unisearch_backend.service.IStatisticsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StatisticsController {

    private final IStatisticsService statisticsService;

    public StatisticsController(IStatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @GetMapping("/statistics")
    public String statistics(Model model) {
        model.addAttribute("stats", statisticsService.getStatistics());
        return "statistics";
    }
}