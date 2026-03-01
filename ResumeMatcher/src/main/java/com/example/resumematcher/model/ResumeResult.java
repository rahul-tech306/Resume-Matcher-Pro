package com.example.resumematcher.model;

import org.springframework.stereotype.Component;

@Component
public class ResumeResult {

    private String fileName;
    private int score;

    public ResumeResult() {
    }

    public ResumeResult(String fileName, int score) {
        this.fileName = fileName;
        this.score = score;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}