package com.anagha.resume_builder.controller;

import com.anagha.resume_builder.dto.SectionRequest;
import com.anagha.resume_builder.dto.SectionResponse;
import com.anagha.resume_builder.service.SectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resumes")
public class SectionController {

    private final SectionService sectionService;

    public SectionController(SectionService sectionService) {
        this.sectionService = sectionService;
    }

    // CREATE
    @PostMapping("/{resumeId}/sections")
    public SectionResponse addSection(@PathVariable Long resumeId,
                                      @RequestBody SectionRequest request) {
        return sectionService.addSection(resumeId, request);
    }

    // READ
    @GetMapping("/{resumeId}/sections")
    public List<SectionResponse> getSections(@PathVariable Long resumeId) {
        return sectionService.getSections(resumeId);
    }

    // DELETE
    @DeleteMapping("/{resumeId}/sections/{sectionId}")
    public ResponseEntity<Void> deleteSection(@PathVariable Long resumeId,
                                              @PathVariable Long sectionId) {
        sectionService.deleteSection(resumeId, sectionId);
        return ResponseEntity.noContent().build();
    }

    // REORDER
    @PutMapping("/{resumeId}/sections/reorder")
    public String reorder(@PathVariable Long resumeId,
                          @RequestBody List<Long> sectionIds) {
        sectionService.reorderSections(resumeId, sectionIds);
        return "Reordered successfully";
    }
}