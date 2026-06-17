package com.sat.model;

public abstract class Task {
    private String taskId;
    private String title;
    private String description;
    private String dueDate;

    public Task(String taskId, String title, String description, String dueDate) {
        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
    }

    public abstract String getStatus();

    // Getters
    public String getTaskId()      { return taskId; }
    public String getTitle()       { return title; }
    public String getDescription() { return description; }
    public String getDueDate()     { return dueDate; }

    // Setters
    public void setTitle(String title)             { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setDueDate(String dueDate)         { this.dueDate = dueDate; }

    @Override
    public String toString() {
        return "[" + taskId + "] " + title + " | Due: " + dueDate + " | " + getStatus();
    }
}