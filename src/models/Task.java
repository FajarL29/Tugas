package models;

import java.time.LocalDate;

/**
 * ABSTRACTION & ENCAPSULATION - Core OOP Pillars
 * This abstract class defines the contract for all task types.
 * Abstraction: Provides abstract method that subclasses must implement.
 * Encapsulation: All fields are private, accessed via getters/setters.
 */
public abstract class Task {
    // ENCAPSULATION: Private fields hidden from external access
    private int id;
    private String title;
    private String description;
    private LocalDate dueDate;
    private String priority;

    public Task(int id, String title, String description, LocalDate dueDate, String priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.priority = priority;
    }

    // ENCAPSULATION: Public getters and setters for controlled access
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    // ABSTRACTION: Abstract method forces subclasses to provide implementation
    // POLYMORPHISM: Each subclass will override this with its own behavior
    public abstract String getTaskType();

    @Override
    public String toString() {
        return String.format("%s: %s (Due: %s)", getTaskType(), getTitle(), getDueDate());
    }
}