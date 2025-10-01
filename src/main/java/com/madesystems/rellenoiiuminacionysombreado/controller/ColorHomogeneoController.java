package com.madesystems.rellenoiiuminacionysombreado.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class ColorHomogeneoController {

    @FXML
    private Pane paneFigura;

    @FXML
    private Button btnMostrar;

    @FXML
    private Button btnRotar;

    @FXML
    private Button btnVolver;

    @FXML
    private Button btnCambiarColor;

    private Polygon poligono;

    @FXML
    private void onMostrar(ActionEvent event) {
        if (poligono == null) {
            poligono = new Polygon();
            poligono.getPoints().addAll(new Double[]{
                    210.0, 150.0,
                    340.0, 110.0,
                    260.0, 250.0
            });
            poligono.setFill(Color.BLUE);
            poligono.setStroke(Color.BLACK);
            paneFigura.getChildren().add(poligono);
        }
    }

    @FXML
    private void onRotar(ActionEvent event) {
        if (poligono != null) {
            poligono.setRotate(poligono.getRotate() + 15); // gira 15 grados más
        }
    }

    @FXML
    private void onCambiarColor(ActionEvent event) {
        if (poligono != null) {
            Color actual = (Color) poligono.getFill();
            Color nuevoColor = actual.equals(Color.BLUE) ? Color.RED : Color.BLUE;
            poligono.setFill(nuevoColor);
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

    @FXML
    public void initialize() {
        // Si quieres iniciar con algo
    }
}
