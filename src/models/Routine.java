package models;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * INHERITANCE & POLYMORPHISM - OOP Pillars
 * Routine extends Task and adds time-specific attributes.
 * POLYMORPHISM: Overrides getTaskType() to return specific type.
 */
public class Routine extends Task {
    private LocalTime startTime;
    private LocalTime endTime;
    private String dayOfWeek;

    public Routine(int id, String title, String description, LocalDate dueDate,
                   String priority, LocalTime startTime, LocalTime endTime, String dayOfWeek) {
        super(id, title, description, dueDate, priority);
        this.startTime = startTime;
        this.endTime = endTime;
        this.dayOfWeek = dayOfWeek;
    }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }

    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }

    // POLYMORPHISM: Provides specific implementation of abstract method
    @Override
    public String getTaskType() {
        return "Routine " + dayOfWeek;
    }
}