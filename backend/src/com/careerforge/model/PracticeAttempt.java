package com.careerforge.model;

import java.sql.Timestamp;

public class PracticeAttempt {
    private int id;
    private int userId;
    private String categorySlug;
    private int totalQuestions;
    private int correctAnswers;
    private double scorePercentage;
    private Timestamp attemptedAt;

    public PracticeAttempt() {}

    public PracticeAttempt(int id, int userId, String categorySlug, int totalQuestions, int correctAnswers, double scorePercentage, Timestamp attemptedAt) {
        this.id = id;
        this.userId = userId;
        this.categorySlug = categorySlug;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.scorePercentage = scorePercentage;
        this.attemptedAt = attemptedAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getCategorySlug() { return categorySlug; }
    public void setCategorySlug(String categorySlug) { this.categorySlug = categorySlug; }

    public int getTotalQuestions() { return totalQuestions; }
    public void setTotalQuestions(int totalQuestions) { this.totalQuestions = totalQuestions; }

    public int getCorrectAnswers() { return correctAnswers; }
    public void setCorrectAnswers(int correctAnswers) { this.correctAnswers = correctAnswers; }

    public double getScorePercentage() { return scorePercentage; }
    public void setScorePercentage(double scorePercentage) { this.scorePercentage = scorePercentage; }

    public Timestamp getAttemptedAt() { return attemptedAt; }
    public void setAttemptedAt(Timestamp attemptedAt) { this.attemptedAt = attemptedAt; }
}
