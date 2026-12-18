package com.careerforge.model;

import java.sql.Timestamp;
import java.util.List;

public class Company {
    private int id;
    private String name;
    private String logoUrl;
    private String industry;
    private String website;
    private String careersUrl;
    private String description;
    private String headquarters;
    private Timestamp createdAt;

    // Detailed company preparation relations
    private List<CompanyHiringProcess> hiringProcess;
    private List<CompanyExamPattern> examPattern;
    private List<CompanyEligibility> eligibility;
    private int activeJobCount;

    public Company() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }

    public String getCareersUrl() { return careersUrl; }
    public void setCareersUrl(String careersUrl) { this.careersUrl = careersUrl; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getHeadquarters() { return headquarters; }
    public void setHeadquarters(String headquarters) { this.headquarters = headquarters; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public List<CompanyHiringProcess> getHiringProcess() { return hiringProcess; }
    public void setHiringProcess(List<CompanyHiringProcess> hiringProcess) { this.hiringProcess = hiringProcess; }

    public List<CompanyExamPattern> getExamPattern() { return examPattern; }
    public void setExamPattern(List<CompanyExamPattern> examPattern) { this.examPattern = examPattern; }

    public List<CompanyEligibility> getEligibility() { return eligibility; }
    public void setEligibility(List<CompanyEligibility> eligibility) { this.eligibility = eligibility; }

    public int getActiveJobCount() { return activeJobCount; }
    public void setActiveJobCount(int activeJobCount) { this.activeJobCount = activeJobCount; }
}
