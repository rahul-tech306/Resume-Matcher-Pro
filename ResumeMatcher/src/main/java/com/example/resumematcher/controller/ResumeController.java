package com.example.resumematcher.controller;

import com.example.resumematcher.model.ResumeResult;
import com.example.resumematcher.service.ResumeMatcherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/resumes")
@CrossOrigin
public class ResumeController {

    @Autowired
    private ResumeMatcherService resumeMatcherService;

    @PostMapping("/rank")
    public List<ResumeResult> rankResumes(
            @RequestParam("jobDesc") String jobDesc,
            @RequestParam("resumes") MultipartFile[] resumes) {

        return resumeMatcherService.match(jobDesc, resumes);
    }
}