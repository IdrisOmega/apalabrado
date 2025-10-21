module org.example.apalabrado {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.apalabrado to javafx.fxml;
    exports org.example.apalabrado;
}