package com.example.resumematcher.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.resumematcher.model.ResumeResult;

import java.util.List;

@Service
public interface ResumeMatcherService {

    List<ResumeResult> match(String jobDesc, MultipartFile[] resumes);
}