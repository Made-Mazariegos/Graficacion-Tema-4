package com.madesystems.rellenoiiuminacionysombreado.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.paint.CycleMethod;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;
import javafx.stage.Stage;

public class MaterialTexturaController {

    @FXML
    private Pane paneFigura;

    @FXML
    private Button btnMostrar;

    @FXML
    private Button btnRotar;

    @FXML
    private Button btnVolver;

    @FXML
    private Button btnCambiarTextura;

    private Rectangle rectangulo;
    private boolean colorOriginal = true;

    private LinearGradient textura1 = new LinearGradient(
            0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.BEIGE),
            new Stop(0.5, Color.WHEAT),
            new Stop(1, Color.BEIGE)
    );

    private LinearGradient textura2 = new LinearGradient(
            0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.LIGHTBLUE),
            new Stop(0.5, Color.LIGHTCYAN),
            new Stop(1, Color.LIGHTBLUE)
    );

    @FXML
    private void onMostrar(ActionEvent event) {
        if (rectangulo == null) {
            rectangulo = new Rectangle(150, 120);
            rectangulo.setFill(textura1);
            rectangulo.setStroke(Color.DARKGRAY);
            rectangulo.setStrokeWidth(5);

            rectangulo.setLayoutX(paneFigura.getPrefWidth()/2 - rectangulo.getWidth()/2);
            rectangulo.setLayoutY(paneFigura.getPrefHeight()/2 - rectangulo.getHeight()/2);

            paneFigura.getChildren().add(rectangulo);
        }
    }

    @FXML
    private void onRotar(ActionEvent event) {
        if (rectangulo != null) {
            rectangulo.setRotate(rectangulo.getRotate() + 15);
        }
    }

    @FXML
    private void onCambiarTextura(ActionEvent event) {
        if (rectangulo != null) {
            if (colorOriginal) {
                rectangulo.setFill(textura2);
            } else {
                rectangulo.setFill(textura1);
            }
            colorOriginal = !colorOriginal;
        }
    }

    @FXML
    private void onVolver(ActionEvent event) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/madesystems/rellenoiiuminacionysombreado/main-view.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) paneFigura.getScene().getWindow();
            stage.setTitle("Menú Principal");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

