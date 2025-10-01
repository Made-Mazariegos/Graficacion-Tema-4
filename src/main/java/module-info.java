module com.madesystems.rellenoiiuminacionysombreado {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;

    exports com.madesystems.rellenoiiuminacionysombreado;
    exports com.madesystems.rellenoiiuminacionysombreado.controller;

    opens com.madesystems.rellenoiiuminacionysombreado.controller to javafx.fxml;
}
