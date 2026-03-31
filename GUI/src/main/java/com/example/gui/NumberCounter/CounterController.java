package com.example.gui.NumberCounter;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CounterController {

    @FXML private Label counterLabel;

    private int count = 0;

    @FXML
    public void initialize() {
        counterLabel.setText(String.valueOf(count));
    }

    @FXML
    private void increment() {
        count++;
        counterLabel.setText(String.valueOf(count));
    }

    @FXML
    private void decrement() {
        count--;
        counterLabel.setText(String.valueOf(count));
    }

    @FXML
    private void reset() {
        count = 0;
        counterLabel.setText(String.valueOf(count));
    }
}