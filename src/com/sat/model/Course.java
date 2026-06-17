package com.sat.model;

import java.util.ArrayList;

public class Course {
    private String courseId;
    private String courseName;
    private String courseCode;
    private ArrayList<Assignment> assignments;

    public Course(String courseId, String courseName, String courseCode) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.assignments = new ArrayList<>();
    }

    public void addAssignment(Assignment a) { assignments.add(a); }
    public void removeAssignment(Assignment a) { assignments.remove(a); }

    public String getCourseId()               { return courseId; }
    public String getCourseName()             { return courseName; }
    public String getCourseCode()             { return courseCode; }
    public ArrayList<Assignment> getAssignments() { return assignments; }

    public void setCourseName(String name)    { this.courseName = name; }
    public void setCourseCode(String code)    { this.courseCode = code; }

    @Override
    public String toString() {
        return courseName + " (" + courseCode + ")";
    }
}