package com.testimx.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Maintains state for a single quiz session. It holds a shuffled list of
 * question indices to ensure that questions appear in a random order
 * without repeating in the same session. Once the list is exhausted
 * the quiz ends.
 */
public class QuizSession {
    private List<Integer> questionOrder;
    private int currentIndex;
    private int score;

    public QuizSession(int totalQuestions) {
        // initialise a list of indices [0..totalQuestions-1]
        questionOrder = new ArrayList<>();
        for (int i = 0; i < totalQuestions; i++) {
            questionOrder.add(i);
        }
        // shuffle to randomize order
        Collections.shuffle(questionOrder);
        currentIndex = 0;
        score = 0;
    }

    /**
     * Returns the next question index or -1 if no more questions remain.
     */
    public int nextQuestion() {
        if (currentIndex < questionOrder.size()) {
            return questionOrder.get(currentIndex++);
        }
        return -1; // indicates no more questions
    }

    /**
     * Increment score by one when a correct answer is given.
     */
    public void incrementScore() {
        score++;
    }

    public int getScore() {
        return score;
    }
}