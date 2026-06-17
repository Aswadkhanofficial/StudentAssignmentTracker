package com.sat.model;

import java.util.ArrayList;

public class Student {
    private String studentId;
    private String name;
    private String username;
    private String password;
    private ArrayList<Course> courses;

    public Student(String studentId, String name, String username, String password) {
        this.studentId = studentId;
        this.name = name;
        this.username = username;
        this.password = password;
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course c) { courses.add(c); }
    public void removeCourse(Course c) { courses.remove(c); }

    public String getStudentId()          { return studentId; }
    public String getName()               { return name; }
    public String getUsername()           { return username; }
    public String getPassword()           { return password; }
    public ArrayList<Course> getCourses() { return courses; }
}