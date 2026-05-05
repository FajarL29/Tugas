module SmartStudyAI {
    requires javafx.base;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    
    exports app;
    exports models;
    exports controllers;
    
    opens controllers to javafx.fxml;
    opens models to javafx.base;
}