module org.example.clientetimbre {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.clientetimbre to javafx.fxml;
    exports org.example.clientetimbre;
}