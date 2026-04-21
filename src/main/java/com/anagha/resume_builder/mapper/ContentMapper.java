package com.anagha.resume_builder.mapper;

import com.anagha.resume_builder.dto.ContentResponse;
import com.anagha.resume_builder.entity.Content;

public class ContentMapper {

    public static ContentResponse toDTO(Content content) {

        ContentResponse dto = new ContentResponse();

        dto.setId(content.getId());
        dto.setTitle(content.getTitle());
        dto.setDescription(content.getDescription());
        dto.setPosition(content.getPosition());

        return dto;
    }
}