package com.education.platform.observer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record CourseEvent(
        String courseId,
        String courseName,
        EventType eventType,
        String message,
        LocalDateTime timestamp
) {
    public enum EventType {
        ANNOUNCEMENT("Announcement"),
        ASSIGNMENT_ADDED("Assignment"),
        GRADES_POSTED("Grades"),
        COURSE_UPDATED("Update");

        private final String displayName;

        EventType(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    public String getFormattedTimestamp() {
        return timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}
