package com.madesystems.rellenoiiuminacionysombreado.controller;

import javafx.animation.RotateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.ColorPicker;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class ModelosBasicosIluminacionController {
    @FXML
    private Pane paneFigura;

    @FXML
    private ColorPicker colorPicker;

    private Group grupo3D;
    private Box cubo;
    private RotateTransition rotacion;
    private PointLight luzPuntual;
    private PhongMaterial material;

    private Pane panefigura; // este es tu Pane en el FXML

    @FXML
    private void onMostrarFigura(ActionEvent event) {
        if (cubo == null) {
            cubo = new Box(150, 150, 150);
            PhongMaterial material = new PhongMaterial(Color.CORNFLOWERBLUE);
            cubo.setMaterial(material);

            cubo.setTranslateX(paneFigura.getPrefWidth() / 2);
            cubo.setTranslateY(paneFigura.getPrefHeight() / 2);
            cubo.setTranslateZ(0);

            PointLight luz = new PointLight(Color.WHITE);
            luz.setTranslateX(paneFigura.getPrefWidth() / 2 + 100);
            luz.setTranslateY(paneFigura.getPrefHeight() / 2 - 100);
            luz.setTranslateZ(-300);

            Group grupo3D = new Group(cubo, luz);

           // Crear SubScene para mostrar el 3D dentro del paneFigura
            SubScene subScene = new SubScene(
                    grupo3D,
                    paneFigura.getWidth(),
                    paneFigura.getHeight(),
                    true,
                    SceneAntialiasing.BALANCED
            );
            subScene.setFill(Color.LIGHTGRAY);

            PerspectiveCamera camara = new PerspectiveCamera(true);
            camara.setTranslateZ(-600);
            camara.setNearClip(0.1);
            camara.setFarClip(1000);

            // Reemplazar contenido del paneFigura por el SubScene
            paneFigura.getChildren().clear();
            paneFigura.getChildren().add(subScene);


        }
    }

    @FXML
    private void onRotar(ActionEvent event) {
        if (cubo != null) {
            if (rotacion == null) {
                rotacion = new RotateTransition(Duration.seconds(10), cubo);
                rotacion.setByAngle(360);
                rotacion.setCycleCount(RotateTransition.INDEFINITE);
                rotacion.setAxis(Rotate.Y_AXIS);
                rotacion.play();
            } else {
                if (rotacion.getStatus() == javafx.animation.Animation.Status.RUNNING) {
                    rotacion.pause();
                } else {
                    rotacion.play();
                }
            }
        }
    }

    @FXML
    private void onCambiarColor(ActionEvent event) {
        if (cubo != null) {
            PhongMaterial material = new PhongMaterial();
            // color elegido como color base (difuso)
            material.setDiffuseColor(colorPicker.getValue());
            // color blanco para que tenga reflejo
            material.setSpecularColor(Color.WHITE);
            material.setSpecularPower(80); // entre 20 y 100 para reflejo fuerte
            cubo.setMaterial(material);
        }
    }

    @FXML
    private void onVolverMenu(ActionEvent event) {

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



