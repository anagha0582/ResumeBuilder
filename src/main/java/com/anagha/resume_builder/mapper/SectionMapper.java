package com.anagha.resume_builder.mapper;

import com.anagha.resume_builder.dto.SectionResponse;
import com.anagha.resume_builder.entity.Section;

public class SectionMapper {

    public static SectionResponse toDTO(Section section) {

        SectionResponse dto = new SectionResponse();

        dto.setId(section.getId());
        dto.setName(section.getName());
        dto.setPosition(section.getPosition());

        return dto;
    }
}