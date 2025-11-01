package com.example;

public class Student {

    private Course course;

    // Dependency Injection via Constructor
    public Student(Course course) {
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("Student is enrolled in: " + course.getCourseName());
    }
}
