package com.example.gui.foodorder;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/example/gui/food-order.fxml")
        );
        Scene scene = new Scene(loader.load(), 700, 500);
        scene.getStylesheets().add(
                getClass().getResource("/com/example/gui/style.css").toExternalForm()
        );
        stage.setTitle("🍔 Food Ordering System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}