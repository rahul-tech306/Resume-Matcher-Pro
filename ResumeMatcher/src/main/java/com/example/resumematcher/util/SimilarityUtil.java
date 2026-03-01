package com.example.resumematcher.util;

import java.util.*;

public class SimilarityUtil {

    public static double cosineSimilarity(Map<String, Integer> jobTF,
                                          Map<String, Integer> resumeTF) {

        Set<String> allWords = new HashSet<>();
        allWords.addAll(jobTF.keySet());
        allWords.addAll(resumeTF.keySet());

        double dotProduct = 0.0;
        double jobMagnitude = 0.0;
        double resumeMagnitude = 0.0;

        for (String word : allWords) {
            int jobValue = jobTF.getOrDefault(word, 0);
            int resumeValue = resumeTF.getOrDefault(word, 0);

            dotProduct += jobValue * resumeValue;
            jobMagnitude += Math.pow(jobValue, 2);
            resumeMagnitude += Math.pow(resumeValue, 2);
        }

        jobMagnitude = Math.sqrt(jobMagnitude);
        resumeMagnitude = Math.sqrt(resumeMagnitude);

        if (jobMagnitude == 0 || resumeMagnitude == 0)
            return 0;

        return dotProduct / (jobMagnitude * resumeMagnitude);
    }
}