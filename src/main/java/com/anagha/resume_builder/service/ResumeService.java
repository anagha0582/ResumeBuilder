package com.anagha.resume_builder.service;

import com.anagha.resume_builder.entity.Resume;
import com.anagha.resume_builder.repository.ResumeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ResumeService {

    private final ResumeRepository resumeRepository;

    public ResumeService(ResumeRepository resumeRepository) {
        this.resumeRepository = resumeRepository;
    }

    public Resume createResume(String title) {
        Resume resume = new Resume();
        resume.setTitle(title);
        resume.setCreatedAt(LocalDateTime.now());
        return resumeRepository.save(resume);
    }

    public List<Resume> getAllResumes() {
        return resumeRepository.findAll();
    }
}