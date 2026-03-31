package com.example.gui.NumberCounter;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // DEBUG (leave this for now)
        URL fxml = getClass().getResource("/com/example/gui/counter.fxml");
        System.out.println("FXML = " + fxml);

        FXMLLoader loader = new FXMLLoader(fxml);

        Scene scene = new Scene(loader.load(), 350, 300);

        scene.getStylesheets().add(
                getClass().getResource("/com/example/gui/style1.css").toExternalForm()
        );

        stage.setTitle("🔢 Number Counter");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}