module com.example.sdt101_hw4 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sdt101_hw4 to javafx.fxml;
    exports com.example.sdt101_hw4;
}