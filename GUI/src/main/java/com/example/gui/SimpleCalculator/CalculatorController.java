package com.example.gui.SimpleCalculator;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CalculatorController {

    @FXML private Label displayLabel;

    private String currentInput = "";
    private double firstNumber = 0;
    private String operator = "";
    private boolean freshInput = false;

    @FXML
    public void initialize() {
        displayLabel.setText("0");
    }

    // Number buttons
    @FXML private void btn0() { appendNumber("0"); }
    @FXML private void btn1() { appendNumber("1"); }
    @FXML private void btn2() { appendNumber("2"); }
    @FXML private void btn3() { appendNumber("3"); }
    @FXML private void btn4() { appendNumber("4"); }
    @FXML private void btn5() { appendNumber("5"); }
    @FXML private void btn6() { appendNumber("6"); }
    @FXML private void btn7() { appendNumber("7"); }
    @FXML private void btn8() { appendNumber("8"); }
    @FXML private void btn9() { appendNumber("9"); }
    @FXML private void btnDot() {
        if (!currentInput.contains(".")) appendNumber(".");
    }

    // Operator buttons
    @FXML private void btnAdd()      { setOperator("+"); }
    @FXML private void btnSubtract() { setOperator("-"); }
    @FXML private void btnMultiply() { setOperator("×"); }
    @FXML private void btnDivide()   { setOperator("÷"); }

    // Equals
    @FXML
    private void btnEquals() {
        if (operator.isEmpty() || currentInput.isEmpty()) return;

        double secondNumber = Double.parseDouble(currentInput);
        double result = 0;

        switch (operator) {
            case "+" -> result = firstNumber + secondNumber;
            case "-" -> result = firstNumber - secondNumber;
            case "×" -> result = firstNumber * secondNumber;
            case "÷" -> {
                if (secondNumber == 0) {
                    displayLabel.setText("Error");
                    currentInput = "";
                    operator = "";
                    return;
                }
                result = firstNumber / secondNumber;
            }
        }

        // Show clean result (no .0 for whole numbers)
        if (result == (long) result) {
            displayLabel.setText(String.valueOf((long) result));
        } else {
            displayLabel.setText(String.valueOf(result));
        }

        currentInput = displayLabel.getText();
        operator = "";
        freshInput = true;
    }

    // Clear
    @FXML
    private void btnClear() {
        currentInput = "";
        operator = "";
        firstNumber = 0;
        freshInput = false;
        displayLabel.setText("0");
    }

    // Backspace
    @FXML
    private void btnBackspace() {
        if (currentInput.length() > 0) {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
            displayLabel.setText(currentInput.isEmpty() ? "0" : currentInput);
        }
    }

    // Helpers
    private void appendNumber(String value) {
        if (freshInput) {
            currentInput = "";
            freshInput = false;
        }
        currentInput += value;
        displayLabel.setText(currentInput);
    }

    private void setOperator(String op) {
        if (!currentInput.isEmpty()) {
            firstNumber = Double.parseDouble(currentInput);
        }
        operator = op;
        freshInput = true;
    }
}