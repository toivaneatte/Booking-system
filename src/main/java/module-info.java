module com.example.ohtu {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ohtu to javafx.fxml;
    exports com.example.ohtu;
}