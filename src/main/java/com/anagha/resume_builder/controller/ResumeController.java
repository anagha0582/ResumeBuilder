package com.anagha.resume_builder.controller;

import com.anagha.resume_builder.dto.ResumeRequestDTO;
import com.anagha.resume_builder.entity.Resume;
import com.anagha.resume_builder.service.ResumeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resumes")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Resume createResume(@RequestBody ResumeRequestDTO request) {
        return resumeService.createResume(request.getTitle());
    }

    @GetMapping
    public List<Resume> getAllResumes() {
        return resumeService.getAllResumes();
    }
}