package com.sat.model;

public class Assignment extends Task {
    private String courseName;
    private boolean completionStatus;

    public Assignment(String taskId, String title, String description,
                      String dueDate, String courseName) {
        super(taskId, title, description, dueDate);
        this.courseName = courseName;
        this.completionStatus = false; // Default: Pending
    }

    @Override
    public String getStatus() {
        return completionStatus ? "Completed" : "Pending";
    }

    public String getCourseName()   { return courseName; }
    public boolean isCompleted()    { return completionStatus; }

    public void setCourseName(String courseName)       { this.courseName = courseName; }
    public void setCompletionStatus(boolean status)    { this.completionStatus = status; }

    public void markComplete() { this.completionStatus = true; }
    public void markPending()  { this.completionStatus = false; }

    @Override
    public String toString() {
        return super.toString() + " | Course: " + courseName;
    }
}