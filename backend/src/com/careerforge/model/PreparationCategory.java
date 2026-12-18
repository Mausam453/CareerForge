package com.careerforge.model;

public class PreparationCategory {
    private int id;
    private String name;
    private String slug;
    private String icon;
    private String description;
    private int totalNotes;
    private int completedNotes;

    public PreparationCategory() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getTotalNotes() { return totalNotes; }
    public void setTotalNotes(int totalNotes) { this.totalNotes = totalNotes; }

    public int getCompletedNotes() { return completedNotes; }
    public void setCompletedNotes(int completedNotes) { this.completedNotes = completedNotes; }
}
