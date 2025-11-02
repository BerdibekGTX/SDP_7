package com.education.platform.observer;

import java.util.*;

public class EducationPlatformDemo {
    public static void main(String[] args) {
        demonstrateObserverPattern();
    }

    private static void demonstrateObserverPattern() {
        Course pythonCourse = new Course("CS101", "Python Programming", "Dr. Smith");
        Course webDevCourse = new Course("CS102", "Web Development", "Dr. Johnson");
        Student alice = new Student("S001", "Alice");
        Student bob = new Student("S002", "Bob");
        Student charlie = new Student("S003", "Charlie");

        System.out.println("\n=== SUBSCRIPTION PHASE ===\n");
        subscribeStudents(pythonCourse, alice, bob);
        subscribeStudents(webDevCourse, alice, charlie);
        pythonCourse.displayCourseInfo();
        webDevCourse.displayCourseInfo();

        System.out.println("\n=== NOTIFICATION PHASE ===\n");
        triggerPythonCourseEvents(pythonCourse);
        triggerWebDevCourseEvents(webDevCourse);

        System.out.println("\n=== UNSUBSCRIPTION PHASE ===\n");
        pythonCourse.unsubscribe(bob);

        System.out.println("\n--- Final Announcement ---");
        pythonCourse.postAnnouncement("Midterm exam will be on November 20th");

        System.out.println("\n=== RESULTS PHASE ===\n");
    }

    private static void subscribeStudents(Course course, Student... students) {
        for (Student student : students) {
            course.subscribe(student);
        }
    }

    private static void subscribeServices(Course course, CourseObserver... services) {
        for (CourseObserver service : services) {
            course.subscribe(service);
        }
    }

    private static void triggerPythonCourseEvents(Course course) {
        System.out.println("--- Python Programming Course ---");
        course.postAnnouncement("Welcome to Python! Start with Chapter 1");
        course.addAssignment("Variables and Data Types", "2025-11-10");
        course.addAssignment("Control Flow Structures", "2025-11-17");
        course.publishGrades(createSampleGrades());
    }

    private static void triggerWebDevCourseEvents(Course course) {
        System.out.println("\n--- Web Development Course ---");
        course.postAnnouncement("Project submission deadline extended");
        course.addAssignment("Build a Responsive Website", "2025-11-15");
        course.publishGrades(createSampleGrades());
    }

    private static Map<String, Integer> createSampleGrades() {
        return Map.of(
                "S001", 95,
                "S002", 88,
                "S003", 92
        );
    }

    private static void displayResults(Student alice, Student bob) {
        alice.displayNotifications();
        bob.displayNotifications();
    }

}