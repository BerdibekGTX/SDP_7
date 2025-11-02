package com.education.platform.observer;

import java.util.*;
public class Student implements CourseObserver {
    private final String studentId;
    private final String name;
    private final List<CourseEvent> notifications;

    public Student(String studentId, String name) {
        this.studentId = Objects.requireNonNull(studentId, "Student ID cannot be null");
        this.name = Objects.requireNonNull(name, "Student name cannot be null");
        this.notifications = new ArrayList<>();
    }

    @Override
    public void update(CourseEvent event) {
        Objects.requireNonNull(event, "Event cannot be null");
        notifications.add(event);
        logNotification(event);
    }

    @Override
    public String getObserverIdentifier() {
        return String.format("Student[%s]:%s", studentId, name);
    }

    private void logNotification(CourseEvent event) {
        System.out.printf(" %s received %s: %s%n",
                name,
                event.eventType().getDisplayName(),
                event.message()
        );
    }

    public void displayNotifications() {
        System.out.printf("%n--- Notifications for %s ---%n", name);

        if (notifications.isEmpty()) {
            System.out.println("No notifications");
            return;
        }

        notifications.forEach(event ->
                System.out.printf("[%s] %s: %s%n",
                        event.getFormattedTimestamp(),
                        event.eventType().getDisplayName(),
                        event.message()
                )
        );
    }

}