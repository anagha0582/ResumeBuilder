package com.anagha.resume_builder.dto;

import lombok.Data;

@Data
public class ContentResponse {

    private Long id;
    private String title;
    private String description;
    private Integer position;
}