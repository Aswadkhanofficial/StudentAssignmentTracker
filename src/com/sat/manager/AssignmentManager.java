package com.sat.manager;

import com.sat.model.Assignment;
import com.sat.model.Course;
import com.sat.model.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AssignmentManager {
    private Student student;

    public AssignmentManager(Student student) {
        this.student = student;
    }

    public void addCourse(Course course) {
        // Check for duplicates
        for (Course c : student.getCourses()) {
            if (c.getCourseCode().equalsIgnoreCase(course.getCourseCode())) return;
        }
        student.addCourse(course);
    }

    public void addAssignment(String courseCode, Assignment assignment) {
        for (Course c : student.getCourses()) {
            if (c.getCourseCode().equalsIgnoreCase(courseCode)) {
                c.addAssignment(assignment);
                return;
            }
        }
    }

    public void markComplete(String taskId) {
        for (Assignment a : getAllAssignments()) {
            if (a.getTaskId().equals(taskId)) {
                a.markComplete();
                return;
            }
        }
    }

    public void markPending(String taskId) {
        for (Assignment a : getAllAssignments()) {
            if (a.getTaskId().equals(taskId)) {
                a.markPending();
                return;
            }
        }
    }

    // Search by title (overloaded)
    public List<Assignment> searchAssignment(String title) {
        List<Assignment> results = new ArrayList<>();
        for (Assignment a : getAllAssignments()) {
            if (a.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(a);
            }
        }
        return results;
    }

    // Search by course name (overloaded)
    public List<Assignment> searchAssignment(String keyword, boolean byCourse) {
        List<Assignment> results = new ArrayList<>();
        for (Assignment a : getAllAssignments()) {
            if (byCourse && a.getCourseName().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(a);
            }
        }
        return results;
    }

    public List<Assignment> getUpcomingDeadlines() {
        List<Assignment> sorted = new ArrayList<>(getAllAssignments());
        sorted.sort(Comparator.comparing(Assignment::getDueDate));
        return sorted;
    }

    public List<Assignment> getPendingAssignments() {
        List<Assignment> pending = new ArrayList<>();
        for (Assignment a : getAllAssignments()) {
            if (!a.isCompleted()) pending.add(a);
        }
        return pending;
    }

    public List<Assignment> getAllAssignments() {
        List<Assignment> all = new ArrayList<>();
        for (Course c : student.getCourses()) {
            all.addAll(c.getAssignments());
        }
        return all;
    }

    public Student getStudent() { return student; }
}