module com.example {
    requires transitive javafx.graphics;
    requires javafx.controls;
    requires javafx.fxml;
    requires hu.szit.resclient;

    opens com.example to javafx.fxml, com.google.gson;
    opens com.example.controllers to javafx.fxml;
    opens com.example.models to javafx.fxml;

    exports com.example;
}
