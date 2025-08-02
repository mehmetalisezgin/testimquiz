package com.testimx.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single user in the quiz system.
 * In a real application users would be persisted to a database. For this
 * educational sample we keep users in-memory.
 */
public class User {
    private String username;
    private String password;
    private List<Integer> scores; // store scores for completed quizzes

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.scores = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Integer> getScores() {
        return scores;
    }

    public void addScore(int score) {
        scores.add(score);
    }
}