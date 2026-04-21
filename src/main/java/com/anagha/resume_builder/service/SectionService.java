package com.anagha.resume_builder.service;

import com.anagha.resume_builder.dto.SectionRequest;
import com.anagha.resume_builder.dto.SectionResponse;
import com.anagha.resume_builder.entity.Resume;
import com.anagha.resume_builder.entity.Section;
import com.anagha.resume_builder.exception.ResourceNotFoundException;
import com.anagha.resume_builder.mapper.SectionMapper;
import com.anagha.resume_builder.repository.ResumeRepository;
import com.anagha.resume_builder.repository.SectionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class SectionService {

    private final SectionRepository sectionRepository;
    private final ResumeRepository resumeRepository;

    public SectionService(SectionRepository sectionRepository,
                          ResumeRepository resumeRepository) {
        this.sectionRepository = sectionRepository;
        this.resumeRepository = resumeRepository;
    }

    // CREATE SECTION
    public SectionResponse addSection(Long resumeId, SectionRequest request) {

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new ResourceNotFoundException("Resume not found"));

        Section section = new Section();
        section.setName(request.getName());
        section.setPosition(request.getPosition());
        section.setResume(resume);

        Section saved = sectionRepository.save(section);

        return SectionMapper.toDTO(saved);
    }

    // GET SECTIONS
    public List<SectionResponse> getSections(Long resumeId) {

        return sectionRepository.findByResumeIdOrderByPositionAsc(resumeId)
                .stream()
                .map(SectionMapper::toDTO)
                .toList();
    }

    // REORDER SECTIONS
    public void reorderSections(Long resumeId, List<Long> sectionIds) {

        for (int i = 0; i < sectionIds.size(); i++) {

            Section section = sectionRepository.findById(sectionIds.get(i))
                    .orElseThrow(() -> new ResourceNotFoundException("Section not found"));

            if (section.getResume() == null ||
                    !Objects.equals(section.getResume().getId(), resumeId)) {
                throw new ResourceNotFoundException("Section does not belong to this resume");
            }

            section.setPosition(i + 1);
            sectionRepository.save(section);
        }
    }

    // DELETE SECTION
    public void deleteSection(Long resumeId, Long sectionId) {

        Section section = sectionRepository.findByIdAndResumeId(sectionId, resumeId)
                .orElseThrow(() -> new ResourceNotFoundException("Section not found for this resume"));

        sectionRepository.delete(section);
    }
}