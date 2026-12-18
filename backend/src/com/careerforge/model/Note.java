package com.careerforge.model;

import java.sql.Timestamp;

public class Note {
    private int id;
    private int categoryId;
    private String categoryName;
    private String categorySlug;
    private String topicName;
    private String easyExplanation;
    private String importantConcepts;
    private String examples;
    private String interviewTips;
    private String faqs;
    private Timestamp createdAt;

    // User interaction flags
    private boolean isCompleted;
    private boolean isBookmarked;

    public Note() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public String getCategorySlug() { return categorySlug; }
    public void setCategorySlug(String categorySlug) { this.categorySlug = categorySlug; }

    public String getTopicName() { return topicName; }
    public void setTopicName(String topicName) { this.topicName = topicName; }

    public String getEasyExplanation() { return easyExplanation; }
    public void setEasyExplanation(String easyExplanation) { this.easyExplanation = easyExplanation; }

    public String getImportantConcepts() { return importantConcepts; }
    public void setImportantConcepts(String importantConcepts) { this.importantConcepts = importantConcepts; }

    public String getExamples() { return examples; }
    public void setExamples(String examples) { this.examples = examples; }

    public String getInterviewTips() { return interviewTips; }
    public void setInterviewTips(String interviewTips) { this.interviewTips = interviewTips; }

    public String getFaqs() { return faqs; }
    public void setFaqs(String faqs) { this.faqs = faqs; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public boolean isCompleted() { return isCompleted; }
    public void setCompleted(boolean completed) { isCompleted = completed; }

    public boolean isBookmarked() { return isBookmarked; }
    public void setBookmarked(boolean bookmarked) { isBookmarked = bookmarked; }
}
