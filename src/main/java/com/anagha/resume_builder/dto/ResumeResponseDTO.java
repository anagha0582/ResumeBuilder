package com.anagha.resume_builder.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResumeResponseDTO {
    private Long id;
    private String title;
    private LocalDateTime createdAt;
}