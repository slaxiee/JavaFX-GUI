module com.example.gui {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.gui.foodorder to javafx.fxml;
    opens com.example.gui.NumberCounter to javafx.fxml;
    opens com.example.gui.SimpleCalculator to javafx.fxml;

    exports com.example.gui.foodorder;
    exports com.example.gui.NumberCounter;
    exports com.example.gui.SimpleCalculator;
}