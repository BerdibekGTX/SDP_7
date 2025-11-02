package com.education.platform.observer;

public interface CourseObserver {
    void update(CourseEvent event);
    String getObserverIdentifier();
}
