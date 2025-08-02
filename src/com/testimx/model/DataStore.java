package com.testimx.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * In-memory storage for users and questions. For a real application
 * you would persist data to a database. This simple example keeps
 * everything in static collections for ease of demonstration.
 */
public class DataStore {
    private static final Map<String, User> users = new HashMap<>();
    private static final List<Question> questions = new ArrayList<>();

    static {
        // populate with a few sample questions
        addSampleQuestions();
    }

    public static void addUser(User user) {
        users.put(user.getUsername(), user);
    }

    public static User getUser(String username) {
        return users.get(username);
    }

    public static boolean userExists(String username) {
        return users.containsKey(username);
    }

    public static List<Question> getQuestions() {
        return questions;
    }

    public static void addQuestion(Question q) {
        questions.add(q);
    }

    public static void removeQuestion(int index) {
        if (index >= 0 && index < questions.size()) {
            questions.remove(index);
        }
    }

    private static void addSampleQuestions() {
        // Add a few sample questions to get started
        List<String> opts1 = new ArrayList<>();
        opts1.add("3");
        opts1.add("4");
        opts1.add("5");
        opts1.add("6");
        questions.add(new Question("What is 2 + 2?", opts1, 1));

        List<String> opts2 = new ArrayList<>();
        opts2.add("Paris");
        opts2.add("London");
        opts2.add("Berlin");
        opts2.add("Madrid");
        questions.add(new Question("Capital of France?", opts2, 0));

        List<String> opts3 = new ArrayList<>();
        opts3.add("Mercury");
        opts3.add("Venus");
        opts3.add("Mars");
        opts3.add("Jupiter");
        questions.add(new Question("Closest planet to the Sun?", opts3, 0));
    }
}