# SmartStudy AI - OOP Pillars Demonstration

This application demonstrates the four pillars of Object-Oriented Programming:

## 1. ABSTRACTION (Task.java)
- `Task` is an abstract class that defines the blueprint for all task types
- Contains abstract method `getTaskType()` that forces subclasses to provide implementation
- Hides complex implementation details from users

## 2. ENCAPSULATION (Task.java, User.java)
- All fields are declared `private` in both Task and User classes
- Public getters/setters provide controlled access to internal state
- Fields cannot be accessed directly from outside the class

## 3. INHERITANCE (Assignment.java, Routine.java, Meeting.java)
- All three concrete classes extend the abstract `Task` class
- They inherit common attributes: id, title, description, dueDate, priority
- Each adds unique attributes:
  - `Assignment`: subject, fileName
  - `Routine`: startTime, endTime, dayOfWeek  
  - `Meeting`: zoomLink, participants, meetingTime

## 4. POLYMORPHISM (All Task subclasses, DashboardController.java, StudyAI.java)

### Runtime Polymorphism:
- `populateTaskCards()` iterates over `ObservableList<Task>` and calls `getTaskType()`
- JVM determines which implementation to call based on actual object type

### Method Overriding:
- Each subclass overrides `getTaskType()` with its own implementation
- Returns type-specific string: "Assignment PBO", "Routine Monday", "Meeting Team Discussion"

### instanceof checks:
- `StudyAI.analyzeSchedule()` uses `instanceof` to check actual object types
- Provides different recommendations based on task type

## File Structure
```
src/
├── models/
│   ├── Task.java        (Abstraction + Encapsulation)
│   ├── User.java        (Encapsulation)
│   ├── Assignment.java  (Inheritance + Polymorphism)
│   ├── Routine.java     (Inheritance + Polymorphism)
│   ├── Meeting.java     (Inheritance + Polymorphism)
│   └── StudyAI.java     (Polymorphism + Singleton)
├── controllers/
│   └── DashboardController.java (Polymorphism in UI)
├── views/
│   └── Dashboard.fxml   (FXML Layout)
└── Main.java
```