package controllers;

// import javafx.fxml.FXMLLoader;
// import javafx.scene.control.TableView;
// import java.net.URL;
// import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.paint.Color;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Font;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import models.*;

/**
 * Dashboard Controller - Demonstrates POLYMORPHISM in UI
 * POLYMORPHISM: populateTaskCards() handles different Task types uniformly
 */
public class DashboardController {

    @FXML private VBox taskListContainer;
    @FXML private VBox chatContainer;
    @FXML private ScrollPane chatScrollPane;
    @FXML private TextField chatInput;
    @FXML private ProgressBar weeklyProgressBar;
    @FXML private Label progressLabel;

    // ObservableList for data binding - POLYMORPHISM in Action
    private ObservableList<Task> currentTasks = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        setupSampleData();
        populateTaskCards();
        setupChatInterface();
        updateProgress();
    }

    private void setupSampleData() {
        currentTasks.addAll(
            new Assignment(1, "OOP Project", "Create UML diagrams", 
                          LocalDate.now().plusDays(3), "High", "PBO", "uml.pdf"),
            new Routine(2, "Morning Study", "Review Java concepts",
                       LocalDate.now(), "Medium", LocalTime.of(8, 0), LocalTime.of(9, 0), "Monday"),
            new Meeting(3, "Team Discussion", "Case study analysis",
                       LocalDate.now().plusDays(1), "High", 
                       "https://zoom.us/j/123", "Team A", LocalTime.of(14, 0))
        );
    }

    /**
     * POLYMORPHISM IN ACTION: Iterates over Task objects without knowing concrete types
     * Each task's getTaskType() method is called polymorphically
     */
    public void populateTaskCards() {
        taskListContainer.getChildren().clear();

        for (Task task : currentTasks) {
            // POLYMORPHISM: Compiler uses Task reference, JVM calls actual object's method
            HBox card = createTaskCard(task);
            taskListContainer.getChildren().add(card);
        }
    }

    /**
     * Creates a styled card for any Task subtype - demonstrates polymorphism
     */
    private HBox createTaskCard(Task task) {
        HBox card = new HBox();
        card.setSpacing(10);
        card.setPadding(new Insets(10));
        card.setAlignment(Pos.CENTER_LEFT);
        card.setStyle("-fx-background-color: #2d2d2d; -fx-background-radius: 8; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");

        VBox infoBox = new VBox(3);
        
        Label typeLabel = new Label(task.getTaskType());
        typeLabel.setTextFill(Color.LIGHTGRAY);
        typeLabel.setFont(Font.font("System", FontWeight.BOLD, 12));

        Label titleLabel = new Label(task.getTitle());
        titleLabel.setTextFill(Color.WHITE);
        titleLabel.setFont(Font.font("System", 14));

        Label dueLabel = new Label("Due: " + task.getDueDate().format(DateTimeFormatter.ofPattern("MMM dd")));
        dueLabel.setTextFill(Color.GRAY);
        dueLabel.setFont(Font.font("System", 11));

        infoBox.getChildren().addAll(typeLabel, titleLabel, dueLabel);
        card.getChildren().add(infoBox);

        return card;
    }

    private void setupChatInterface() {
        chatContainer.setSpacing(5);
        chatContainer.setPadding(new Insets(5));
    }

    @FXML
    private void handleSendMessage(ActionEvent event) {
        String message = chatInput.getText().trim();
        if (!message.isEmpty()) {
            addChatMessage("You", message, true);
            chatInput.clear();
        }
    }

    @FXML
    private void handleAIAdvice(ActionEvent event) {
        // POLYMORPHISM: StudyAI analyzes tasks using instanceof checks
        List<String> recommendations = StudyAI.getInstance().analyzeSchedule(currentTasks);
        List<String> allMessages = new java.util.ArrayList<>();
        allMessages.add(StudyAI.getInstance().getOverallAdvice(currentTasks));
        allMessages.addAll(recommendations);

        addChatMessage("AI Assistant", allMessages.get(0), false);
        for (int i = 1; i < allMessages.size(); i++) {
            addChatMessage("AI Assistant", allMessages.get(i), false);
        }
    }

    private void addChatMessage(String sender, String message, boolean isUser) {
        HBox messageBox = new HBox();
        messageBox.setAlignment(isUser ? Pos.CENTER_RIGHT : Pos.CENTER_LEFT);

        Label msgLabel = new Label(sender + ": " + message);
        msgLabel.setWrapText(true);
        msgLabel.setMaxWidth(200);
        msgLabel.setTextFill(Color.WHITE);
        msgLabel.setFont(Font.font("System", 12));
        msgLabel.setPadding(new Insets(8));
        msgLabel.setStyle(isUser ? 
            "-fx-background-color: #4a90d9; -fx-background-radius: 15;" : 
            "-fx-background-color: #404040; -fx-background-radius: 15;");

        messageBox.getChildren().add(msgLabel);
        chatContainer.getChildren().add(messageBox);
    }

    private void updateProgress() {
        int completed = (int)(Math.random() * 100);
        weeklyProgressBar.setProgress(completed / 100.0);
        progressLabel.setText("You completed " + completed + "%");
    }

    public ObservableList<Task> getCurrentTasks() {
        return currentTasks;
    }
}