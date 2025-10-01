package com.madesystems.rellenoiiuminacionysombreado.controller;

import javafx.animation.Animation;
import javafx.animation.RotateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;

public class PhongController {

    @FXML
    private Pane paneFigura;

    @FXML
    private Button btnMostrar, btnAplicarPhong, btnRotar, btnVolver;

    @FXML
    private ColorPicker colorPicker;

    private Sphere esfera;
    private RotateTransition rotacion;
    private Group grupo3D;

    @FXML
    private void onMostrar(ActionEvent event) {
        if (esfera == null) {
            esfera = new Sphere(75); // Radio de la esfera

            PhongMaterial material = new PhongMaterial(Color.CORNFLOWERBLUE);
            esfera.setMaterial(material);

            // Centrar la esfera en el Pane
            double centerX = paneFigura.getWidth() / 20;
            double centerY = paneFigura.getHeight() / 20;
            esfera.setTranslateX(centerX);
            esfera.setTranslateY(centerY);
            esfera.setTranslateZ(0);

            // Luz para resaltar Phong
            PointLight luz = new PointLight(Color.WHITE);
            luz.setTranslateX(paneFigura.getPrefWidth() / 2 + 100);
            luz.setTranslateY(paneFigura.getPrefHeight() / 2 - 100);
            luz.setTranslateZ(-300);

            grupo3D = new Group(esfera, luz);

            SubScene subScene = new SubScene(grupo3D, paneFigura.getWidth(), paneFigura.getHeight(), true, SceneAntialiasing.BALANCED);
            subScene.widthProperty().bind(paneFigura.widthProperty());
            subScene.heightProperty().bind(paneFigura.heightProperty());
            subScene.setFill(Color.LIGHTGRAY);

            PerspectiveCamera camara = new PerspectiveCamera(true);
            camara.setTranslateZ(-600);
            camara.setNearClip(0.1);
            camara.setFarClip(1000);
            subScene.setCamera(camara);

            paneFigura.getChildren().clear();
            paneFigura.getChildren().add(subScene);
        }
    }
    @FXML
    private void onAplicarPhong(ActionEvent event) {
        if (esfera != null) {
            PhongMaterial material = new PhongMaterial();
            // Color base de la esfera (puede elegirse)
            material.setDiffuseColor(colorPicker != null ? colorPicker.getValue() : Color.CORNFLOWERBLUE);
            // Reflejo más pronunciado que Gouraud para Phong
            material.setSpecularColor(Color.WHITE);
            material.setSpecularPower(80); // mayor que Gouraud para Phong
            esfera.setMaterial(material);
        }
    }
    @FXML
    private void onRotar(ActionEvent event) {
        if (esfera != null) {
            if (rotacion == null) {
                rotacion = new RotateTransition(Duration.seconds(10), grupo3D);
                rotacion.setByAngle(360);
                rotacion.setCycleCount(RotateTransition.INDEFINITE);
                rotacion.setAxis(Rotate.Y_AXIS);
                rotacion.play();
            } else {
                if (rotacion.getStatus() == Animation.Status.RUNNING) {
                    rotacion.pause();
                } else {
                    rotacion.play();
                }
            }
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
