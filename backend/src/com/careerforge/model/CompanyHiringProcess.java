package com.careerforge.model;

public class CompanyHiringProcess {
    private int id;
    private int companyId;
    private int roundNumber;
    private String roundName;
    private String roundType;
    private String description;

    public CompanyHiringProcess() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCompanyId() { return companyId; }
    public void setCompanyId(int companyId) { this.companyId = companyId; }

    public int getRoundNumber() { return roundNumber; }
    public void setRoundNumber(int roundNumber) { this.roundNumber = roundNumber; }

    public String getRoundName() { return roundName; }
    public void setRoundName(String roundName) { this.roundName = roundName; }

    public String getRoundType() { return roundType; }
    public void setRoundType(String roundType) { this.roundType = roundType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
