package com.anagha.resume_builder.controller;

import com.anagha.resume_builder.dto.ContentRequest;
import com.anagha.resume_builder.dto.ContentResponse;
import com.anagha.resume_builder.service.ContentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sections")
public class ContentController {

    private final ContentService contentService;

    public ContentController(ContentService contentService) {
        this.contentService = contentService;
    }

    // CREATE
    @PostMapping("/{sectionId}/contents")
    public ContentResponse addContent(@PathVariable Long sectionId,
                                      @RequestBody ContentRequest request) {
        return contentService.addContent(sectionId, request);
    }

    // READ
    @GetMapping("/{sectionId}/contents")
    public List<ContentResponse> getContents(@PathVariable Long sectionId) {
        return contentService.getContents(sectionId);
    }

    // UPDATE
    @PutMapping("/contents/{contentId}")
    public ContentResponse updateContent(@PathVariable Long contentId,
                                         @RequestBody ContentRequest request) {
        return contentService.updateContent(contentId, request);
    }

    // DELETE
    @DeleteMapping("/contents/{contentId}")
    public String deleteContent(@PathVariable Long contentId) {
        contentService.deleteContent(contentId);
        return "Deleted successfully";
    }
}