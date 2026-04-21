package com.anagha.resume_builder.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SectionRequest {

    @NotBlank(message = "Section name cannot be empty")
    private String name;

    @Min(value = 1, message = "Position must be >= 1")
    private int position;
}