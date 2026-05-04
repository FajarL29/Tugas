package models;

import java.time.LocalDate;

/**
 * INHERITANCE & POLYMORPHISM - OOP Pillars
 * Assignment extends Task and inherits all its properties.
 * POLYMORPHISM: Overrides getTaskType() to return specific type.
 */
public class Assignment extends Task {
    private String subject;
    private String fileName;

    public Assignment(int id, String title, String description, LocalDate dueDate, 
                     String priority, String subject, String fileName) {
        super(id, title, description, dueDate, priority);
        this.subject = subject;
        this.fileName = fileName;
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    // POLYMORPHISM: Provides specific implementation of abstract method
    @Override
    public String getTaskType() {
        return "Assignment " + subject;
    }
}