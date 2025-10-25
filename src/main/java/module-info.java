module com.example.arkanoid1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires annotations;

    opens com.example.arkanoid1 to javafx.fxml;
    exports com.example.arkanoid1;
}