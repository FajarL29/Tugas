package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
public void start(Stage primaryStage) throws Exception {
    // Gunakan URL biar gampang di-debug
    java.net.URL fxmlLocation = getClass().getResource("/resources/Dashboard.fxml");
    
    if (fxmlLocation == null) {
        // Ini bakal muncul di terminal kalau path-nya salah
        System.out.println("ERROR: File Dashboard.fxml tidak ditemukan di /bin/resources/");
        return; 
    }

    FXMLLoader loader = new FXMLLoader(fxmlLocation);
    BorderPane root = loader.load();
    
    Scene scene = new Scene(root, 800, 600);
    
    // Cek Stylesheet juga
    java.net.URL cssLocation = getClass().getResource("/resources/styles.css");
    if (cssLocation != null) {
        scene.getStylesheets().add(cssLocation.toExternalForm());
    }

    primaryStage.setTitle("SmartStudy AI");
    primaryStage.setScene(scene);
    primaryStage.show();
}

    public static void main(String[] args) {
        launch(args);
    }
}