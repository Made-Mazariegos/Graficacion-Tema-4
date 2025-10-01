package com.madesystems.rellenoiiuminacionysombreado;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("/com/madesystems/rellenoiiuminacionysombreado/main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 612, 400);
        stage.setTitle("Menú Principal - Relleno, Iluminación y Sombreado");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}



