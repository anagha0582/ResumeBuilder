package com.anagha.resume_builder.repository;

import com.anagha.resume_builder.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ContentRepository extends JpaRepository<Content, Long> {

    // Get all contents in a section ordered by position
    List<Content> findBySection_IdOrderByPositionAsc(Long sectionId);

    // Prevent duplicate title inside same section (useful for validation)
    Optional<Content> findBySection_IdAndTitle(Long sectionId, String title);
}