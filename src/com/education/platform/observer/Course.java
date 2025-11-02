package com.education.platform.observer;

import java.time.LocalDateTime;
import java.util.*;

public class Course {
    private final String courseId;
    private final String courseName;
    private final String instructor;
    private final Set<CourseObserver> observers;
    private final List<Assignment> assignments;
    private final List<String> announcements;

    public Course(String courseId, String courseName, String instructor) {
        this.courseId = Objects.requireNonNull(courseId, "Course ID cannot be null");
        this.courseName = Objects.requireNonNull(courseName, "Course name cannot be null");
        this.instructor = Objects.requireNonNull(instructor, "Instructor name cannot be null");
        this.observers = new HashSet<>();
        this.assignments = new ArrayList<>();
        this.announcements = new ArrayList<>();
    }

    public void subscribe(CourseObserver observer) {
        Objects.requireNonNull(observer, "Observer cannot be null");
        if (observers.add(observer)) {
            System.out.printf(" %s subscribed to %s%n",
                    observer.getObserverIdentifier(), courseName);
        }
    }

    public void unsubscribe(CourseObserver observer) {
        Objects.requireNonNull(observer, "Observer cannot be null");
        if (observers.remove(observer)) {
            System.out.printf(" %s unsubscribed from %s%n",
                    observer.getObserverIdentifier(), courseName);
        }
    }

    private void notifyObservers(CourseEvent.EventType eventType, String message) {
        CourseEvent event = new CourseEvent(
                courseId,
                courseName,
                eventType,
                message,
                LocalDateTime.now()
        );

        observers.forEach(observer -> observer.update(event));
    }

    public void postAnnouncement(String announcement) {
        Objects.requireNonNull(announcement, "Announcement cannot be null");
        if (announcement.isBlank()) {
            throw new IllegalArgumentException("Announcement cannot be empty");
        }

        announcements.add(announcement);
        notifyObservers(CourseEvent.EventType.ANNOUNCEMENT, announcement);
    }

    public void addAssignment(String title, String dueDate) {
        Objects.requireNonNull(title, "Assignment title cannot be null");
        Objects.requireNonNull(dueDate, "Due date cannot be null");

        if (title.isBlank() || dueDate.isBlank()) {
            throw new IllegalArgumentException("Title and due date cannot be empty");
        }

        assignments.add(new Assignment(title, dueDate));
        String message = String.format("'%s' (Due: %s)", title, dueDate);
        notifyObservers(CourseEvent.EventType.ASSIGNMENT_ADDED, message);
    }

    public void publishGrades(Map<String, Integer> gradesData) {
        Objects.requireNonNull(gradesData, "Grades data cannot be null");
        if (gradesData.isEmpty()) {
            throw new IllegalArgumentException("Grades data cannot be empty");
        }

        notifyObservers(CourseEvent.EventType.GRADES_POSTED,
                String.format("Grades posted for %d students", gradesData.size()));
    }

    public void displayCourseInfo() {
        System.out.printf("%n╔════ %s ════╗%n", courseName);
        System.out.printf("║ ID: %s%n", courseId);
        System.out.printf("║ Instructor: %s%n", instructor);
        System.out.printf("║ Subscribers: %d%n", observers.size());
        System.out.printf("║ Assignments: %d%n", assignments.size());
        System.out.printf("║ Announcements: %d%n", announcements.size());
        System.out.println("╚════════════════╝");
    }

    private static class Assignment {
        private final String title;
        private final String dueDate;
        private final LocalDateTime createdAt;

        public Assignment(String title, String dueDate) {
            this.title = title;
            this.dueDate = dueDate;
            this.createdAt = LocalDateTime.now();
        }
    }
}