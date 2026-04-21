package com.anagha.resume_builder.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SectionResponse {

    private Long id;
    private String name;
    private int position;
}