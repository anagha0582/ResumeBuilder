package com.anagha.resume_builder.service;

import com.anagha.resume_builder.dto.ContentRequest;
import com.anagha.resume_builder.dto.ContentResponse;
import com.anagha.resume_builder.entity.Content;
import com.anagha.resume_builder.entity.Section;
import com.anagha.resume_builder.exception.ResourceNotFoundException;
import com.anagha.resume_builder.mapper.ContentMapper;
import com.anagha.resume_builder.repository.ContentRepository;
import com.anagha.resume_builder.repository.SectionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContentService {

    private final ContentRepository contentRepository;
    private final SectionRepository sectionRepository;

    public ContentService(ContentRepository contentRepository,
                          SectionRepository sectionRepository) {
        this.contentRepository = contentRepository;
        this.sectionRepository = sectionRepository;
    }

    // CREATE
    public ContentResponse addContent(Long sectionId, ContentRequest request) {

        Section section = sectionRepository.findById(sectionId)
                .orElseThrow(() -> new ResourceNotFoundException("Section not found"));

        List<Content> existing =
                contentRepository.findBySection_IdOrderByPositionAsc(sectionId);

        Content content = new Content();
        content.setTitle(request.getTitle());
        content.setDescription(request.getDescription());
        content.setSection(section);
        content.setPosition(existing.size() + 1);

        Content saved = contentRepository.save(content);

        return ContentMapper.toDTO(saved);
    }

    // READ
    public List<ContentResponse> getContents(Long sectionId) {

        return contentRepository.findBySection_IdOrderByPositionAsc(sectionId)
                .stream()
                .map(ContentMapper::toDTO)
                .toList();
    }

    // UPDATE
    public ContentResponse updateContent(Long contentId, ContentRequest request) {

        Content content = contentRepository.findById(contentId)
                .orElseThrow(() -> new ResourceNotFoundException("Content not found"));

        content.setTitle(request.getTitle());
        content.setDescription(request.getDescription());

        return ContentMapper.toDTO(contentRepository.save(content));
    }

    // DELETE
    public void deleteContent(Long contentId) {

        Content content = contentRepository.findById(contentId)
                .orElseThrow(() -> new ResourceNotFoundException("Content not found"));

        contentRepository.delete(content);
    }
}