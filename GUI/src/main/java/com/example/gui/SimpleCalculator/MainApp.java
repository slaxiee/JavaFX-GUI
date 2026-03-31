package com.example.gui.SimpleCalculator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/example/gui/calculator.fxml")
        );
        Scene scene = new Scene(loader.load(), 320, 450);
        scene.getStylesheets().add(
                getClass().getResource("/com/example/gui/style2.css").toExternalForm()
        );
        stage.setTitle("🧮 Simple Calculator");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
