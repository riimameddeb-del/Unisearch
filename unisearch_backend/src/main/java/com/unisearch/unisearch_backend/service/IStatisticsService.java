package com.unisearch.unisearch_backend.service;

import com.unisearch.unisearch_backend.dto.IndexStatisticsDTO;

public interface IStatisticsService {

    IndexStatisticsDTO getStatistics();
}