package models;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * INHERITANCE & POLYMORPHISM - OOP Pillars
 * Meeting extends Task with video conferencing support.
 * POLYMORPHISM: Overrides getTaskType() to return specific type.
 */
public class Meeting extends Task {
    private String zoomLink;
    private String participants;
    private LocalTime meetingTime;

    public Meeting(int id, String title, String description, LocalDate dueDate,
                   String priority, String zoomLink, String participants, LocalTime meetingTime) {
        super(id, title, description, dueDate, priority);
        this.zoomLink = zoomLink;
        this.participants = participants;
        this.meetingTime = meetingTime;
    }

    public String getZoomLink() { return zoomLink; }
    public void setZoomLink(String zoomLink) { this.zoomLink = zoomLink; }

    public String getParticipants() { return participants; }
    public void setParticipants(String participants) { this.participants = participants; }

    public LocalTime getMeetingTime() { return meetingTime; }
    public void setMeetingTime(LocalTime meetingTime) { this.meetingTime = meetingTime; }

    // POLYMORPHISM: Provides specific implementation of abstract method
    @Override
    public String getTaskType() {
        return "Meeting " + getTitle();
    }
}