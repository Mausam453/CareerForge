package com.careerforge.model;

public class CompanyExamPattern {
    private int id;
    private int companyId;
    private String sectionName;
    private int questionCount;
    private int durationMinutes;
    private int marks;
    private String negativeMarking;
    private String difficulty;

    public CompanyExamPattern() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCompanyId() { return companyId; }
    public void setCompanyId(int companyId) { this.companyId = companyId; }

    public String getSectionName() { return sectionName; }
    public void setSectionName(String sectionName) { this.sectionName = sectionName; }

    public int getQuestionCount() { return questionCount; }
    public void setQuestionCount(int questionCount) { this.questionCount = questionCount; }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }

    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }

    public String getNegativeMarking() { return negativeMarking; }
    public void setNegativeMarking(String negativeMarking) { this.negativeMarking = negativeMarking; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
}
