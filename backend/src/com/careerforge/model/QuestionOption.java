package com.careerforge.model;

public class QuestionOption {
    private int id;
    private int questionId;
    private String optionLetter;
    private String optionText;
    private boolean isCorrect;

    public QuestionOption() {}

    public QuestionOption(int id, int questionId, String optionLetter, String optionText, boolean isCorrect) {
        this.id = id;
        this.questionId = questionId;
        this.optionLetter = optionLetter;
        this.optionText = optionText;
        this.isCorrect = isCorrect;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getQuestionId() { return questionId; }
    public void setQuestionId(int questionId) { this.questionId = questionId; }

    public String getOptionLetter() { return optionLetter; }
    public void setOptionLetter(String optionLetter) { this.optionLetter = optionLetter; }

    public String getOptionText() { return optionText; }
    public void setOptionText(String optionText) { this.optionText = optionText; }

    public boolean isCorrect() { return isCorrect; }
    public void setCorrect(boolean correct) { isCorrect = correct; }
}
