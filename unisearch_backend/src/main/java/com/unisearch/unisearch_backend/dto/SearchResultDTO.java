package com.unisearch.unisearch_backend.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SearchResultDTO {

    private Long id;

    private String title;

    private String description;

    @JsonIgnore
    private String filePath;

    private Double score;
}