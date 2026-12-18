package com.careerforge.model;

public class DsaProblem {
    private int id;
    private int topicId;
    private String topicName;
    private String title;
    private String difficulty;
    private String companyTags;
    private String problemUrl;
    private String description;
    private String solutionApproach;
    private String status; // NOT_STARTED, IN_PROGRESS, SOLVED

    public DsaProblem() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getTopicId() { return topicId; }
    public void setTopicId(int topicId) { this.topicId = topicId; }

    public String getTopicName() { return topicName; }
    public void setTopicName(String topicName) { this.topicName = topicName; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public String getCompanyTags() { return companyTags; }
    public void setCompanyTags(String companyTags) { this.companyTags = companyTags; }

    public String getProblemUrl() { return problemUrl; }
    public void setProblemUrl(String problemUrl) { this.problemUrl = problemUrl; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSolutionApproach() { return solutionApproach; }
    public void setSolutionApproach(String solutionApproach) { this.solutionApproach = solutionApproach; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
