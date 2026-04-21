package com.anagha.resume_builder.repository;

import com.anagha.resume_builder.entity.Section;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SectionRepository extends JpaRepository<Section, Long> {

    List<Section> findByResumeIdOrderByPositionAsc(Long resumeId);

    Optional<Section> findByResumeIdAndName(Long resumeId, String name);

    Optional<Section> findByIdAndResumeId(Long id, Long resumeId);
}