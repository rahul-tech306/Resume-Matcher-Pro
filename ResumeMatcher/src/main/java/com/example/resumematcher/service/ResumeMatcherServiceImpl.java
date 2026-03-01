package com.example.resumematcher.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.resumematcher.model.ResumeResult;
import com.example.resumematcher.util.SimilarityUtil;
import com.example.resumematcher.util.TextProcessor;

@Service
public class ResumeMatcherServiceImpl implements ResumeMatcherService {

    @Override
    public List<ResumeResult> match(String jobDesc, MultipartFile[] resumes) {

        List<ResumeResult> results = new ArrayList<>();

        // Process Job Description
        List<String> jobTokens = TextProcessor.tokenize(jobDesc);
        Map<String, Integer> jobTF = TextProcessor.termFrequency(jobTokens);

        for (MultipartFile file : resumes) {

            try {
                String resumeText = new String(file.getBytes());

                List<String> resumeTokens = TextProcessor.tokenize(resumeText);
                Map<String, Integer> resumeTF = TextProcessor.termFrequency(resumeTokens);

                double similarity =
                        SimilarityUtil.cosineSimilarity(jobTF, resumeTF);

                int score = (int) (similarity * 100);

                results.add(new ResumeResult(file.getOriginalFilename(), score));

            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        results.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));

        return results;
    }
}
