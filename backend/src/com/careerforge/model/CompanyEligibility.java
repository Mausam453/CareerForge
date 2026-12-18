package com.careerforge.model;

public class CompanyEligibility {
    private int id;
    private int companyId;
    private String degree;
    private String branch;
    private String batch;
    private String minCgpa;
    private String maxBacklogs;
    private String gapCriteria;

    public CompanyEligibility() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCompanyId() { return companyId; }
    public void setCompanyId(int companyId) { this.companyId = companyId; }

    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public String getBatch() { return batch; }
    public void setBatch(String batch) { this.batch = batch; }

    public String getMinCgpa() { return minCgpa; }
    public void setMinCgpa(String minCgpa) { this.minCgpa = minCgpa; }

    public String getMaxBacklogs() { return maxBacklogs; }
    public void setMaxBacklogs(String maxBacklogs) { this.maxBacklogs = maxBacklogs; }

    public String getGapCriteria() { return gapCriteria; }
    public void setGapCriteria(String gapCriteria) { this.gapCriteria = gapCriteria; }
}
