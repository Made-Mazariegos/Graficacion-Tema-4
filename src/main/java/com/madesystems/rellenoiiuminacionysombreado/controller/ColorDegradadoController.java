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
import javafx.scene.shape.Polygon;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;
import javafx.stage.Stage;

public class ColorDegradadoController {
    @FXML
    private Pane paneFigura;

    @FXML
    private Button btnMostrar;

    @FXML
    private Button btnRotar;

    @FXML
    private Button btnVolver;

    @FXML
    private Button btnCambiarDegradado;

    private Polygon poligono;
    private boolean colorOriginal = true;

    private LinearGradient gradiente1 = new LinearGradient(
            0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.RED),
            new Stop(1, Color.YELLOW));

    private LinearGradient gradiente2 = new LinearGradient(
            0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.BLUE),
            new Stop(1, Color.GREEN));

    @FXML
    private void onMostrar(ActionEvent event) {
        if (poligono == null) {
            poligono = new Polygon();
            poligono.getPoints().addAll(new Double[]{
                    -50.0, -50.0,
                    50.0, -50.0,
                    0.0, 50.0
            });
            poligono.setFill(gradiente1);
            poligono.setStroke(Color.BLACK);

            poligono.setLayoutX(paneFigura.getPrefWidth() / 2);
            poligono.setLayoutY(paneFigura.getPrefHeight() / 2);

            paneFigura.getChildren().add(poligono);
        }
    }

    @FXML
    private void onRotar(ActionEvent event) {
        if (poligono != null) {
            poligono.setRotate(poligono.getRotate() + 15);
        }
    }

    @FXML
    private void onCambiarDegradado(ActionEvent event) {
        if (poligono != null) {
            if (colorOriginal) {
                poligono.setFill(gradiente2);
            } else {
                poligono.setFill(gradiente1);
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

