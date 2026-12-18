package com.careerforge.model;

import java.util.ArrayList;
import java.util.List;

public class PracticeQuestion {
    private int id;
    private String categorySlug;
    private String topic;
    private Integer companyId;
    private String companyName;
    private String difficulty;
    private String questionText;
    private String explanation;
    private List<QuestionOption> options = new ArrayList<>();

    public PracticeQuestion() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCategorySlug() { return categorySlug; }
    public void setCategorySlug(String categorySlug) { this.categorySlug = categorySlug; }

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public Integer getCompanyId() { return companyId; }
    public void setCompanyId(Integer companyId) { this.companyId = companyId; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public String getQuestionText() { return questionText; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }

    public String getExplanation() { return explanation; }
    public void setExplanation(String explanation) { this.explanation = explanation; }

    public List<QuestionOption> getOptions() { return options; }
    public void setOptions(List<QuestionOption> options) { this.options = options; }
}
