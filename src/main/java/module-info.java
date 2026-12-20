module com.example.practicaandy {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.practicaandy.controladores to javafx.fxml;
    opens com.example.practicaandy to javafx.fxml;
    opens com.example.practicaandy.modelos to javafx.base;
    exports com.example.practicaandy;
}