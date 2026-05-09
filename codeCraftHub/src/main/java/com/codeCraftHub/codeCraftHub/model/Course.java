package com.codeCraftHub.codeCraftHub.model;



import java.util.UUID;

public class Course {
    private String id;
    private String name;
    private String description;
    private String targetCompletionDate;
    private String status; // Not Started, In Progress, Completed

    public Course() {
        this.id = UUID.randomUUID().toString();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getTargetCompletionDate() { return targetCompletionDate; }
    public void setTargetCompletionDate(String date) { this.targetCompletionDate = date; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}