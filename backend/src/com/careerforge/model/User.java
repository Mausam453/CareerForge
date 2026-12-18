package com.careerforge.model;

import java.sql.Timestamp;

public class User {
    private int id;
    private String name;
    private String email;
    private transient String passwordHash;
    private transient String salt;
    private String phone;
    private String college;
    private String degree;
    private String branch;
    private int gradYear;
    private String skills;
    private String role;
    private Timestamp createdAt;

    public User() {}

    public User(int id, String name, String email, String phone, String college, String degree, String branch, int gradYear, String skills, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.college = college;
        this.degree = degree;
        this.branch = branch;
        this.gradYear = gradYear;
        this.skills = skills;
        this.role = role;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getSalt() { return salt; }
    public void setSalt(String salt) { this.salt = salt; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }

    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public int getGradYear() { return gradYear; }
    public void setGradYear(int gradYear) { this.gradYear = gradYear; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
