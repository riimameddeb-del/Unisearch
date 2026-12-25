package com.unisearch.unisearch_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DocumentSearchDTO {

    private Long id;

    private String title;

    private String description;

    private String filePath;
}