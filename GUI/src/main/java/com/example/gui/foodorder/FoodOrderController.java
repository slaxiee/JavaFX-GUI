package com.example.gui.foodorder;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class FoodOrderController {

    @FXML private ListView<String> orderListView;
    @FXML private Label totalLabel;

    private final ObservableList<String> orderItems = FXCollections.observableArrayList();
    private double total = 0.0;

    @FXML
    public void initialize() {
        orderListView.setItems(orderItems);
    }

    @FXML private void addBurger()   { addItem("🍔 Burger", 120); }
    @FXML private void addPizza()    { addItem("🍕 Pizza", 250); }
    @FXML private void addFries()    { addItem("🍟 Fries", 80); }
    @FXML private void addSoda()     { addItem("🥤 Soda", 60); }
    @FXML private void addIceCream() { addItem("🍦 Ice Cream", 90); }

    private void addItem(String name, double price) {
        orderItems.add(name + "  —  ₱" + String.format("%.2f", price));
        total += price;
        totalLabel.setText("Total: ₱" + String.format("%.2f", total));
    }

    @FXML
    private void clearOrder() {
        orderItems.clear();
        total = 0.0;
        totalLabel.setText("Total: ₱0.00");
    }

    @FXML
    private void placeOrder() {
        if (orderItems.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Empty Order", "Please add items before placing your order.");
            return;
        }
        showAlert(Alert.AlertType.INFORMATION, "Order Placed! 🎉",
                "Your order has been placed successfully!\nTotal: ₱" + String.format("%.2f", total));
        clearOrder();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
