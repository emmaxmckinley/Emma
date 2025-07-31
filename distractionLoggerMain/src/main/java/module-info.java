module com.example.distractionloggermain {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.distractionloggermain to javafx.fxml;
    exports com.example.distractionloggermain;
}