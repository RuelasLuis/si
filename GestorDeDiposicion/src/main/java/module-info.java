module GestorDeDiposicion {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    opens org.example to javafx.fxml, javafx.controls,javafx.graphics;
}
