package com.testimx.model;

import java.util.List;

/**
 * Simple POJO representing a quiz question. Each question has a prompt,
 * four options, and the index of the correct answer.
 */
public class Question {
    private String prompt;
    private List<String> options;
    private int correctIndex;

    public Question(String prompt, List<String> options, int correctIndex) {
        this.prompt = prompt;
        this.options = options;
        this.correctIndex = correctIndex;
    }

    public String getPrompt() {
        return prompt;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }
}