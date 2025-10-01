package com.madesystems.rellenoiiuminacionysombreado.controller;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class MainController {
    @FXML
    private Button btnColorHomogeneo;

    @FXML
    private Button btnColorDegradado;

    @FXML
    private Button btnMaterialTextura;

    @FXML
    private Button btnModelosBasicosDeIIuminacion;

    @FXML
    private Button btnInterpolado;

    @FXML
    private Button btnGouraud;

    @FXML
    private Button btnPhong;

    @FXML
    private void onColorHomogeneo(ActionEvent event) {
        abrirVentana("/com/madesystems/rellenoiiuminacionysombreado/colorhomogeneo-view.fxml", "Color Homogéneo", event);
    }

    @FXML
    private void onColorDegradado(ActionEvent event) {
        abrirVentana("/com/madesystems/rellenoiiuminacionysombreado/colordegradado-view.fxml", "Color Degradado", event);
    }

    @FXML
    private void onMaterialTextura(ActionEvent event) {
        abrirVentana("/com/madesystems/rellenoiiuminacionysombreado/materialtextura-view.fxml", "Material y Textura", event);
    }

    @FXML
    private void onModelosBasicosDeIIuminacion(ActionEvent event) {
        abrirVentana("/com/madesystems/rellenoiiuminacionysombreado/modelosbasicosiluminacion-view.fxml",
                "Modelos Básicos de Iluminación", event);
    }


    @FXML
    private void onGouraud(ActionEvent event) {
        abrirVentana("/com/madesystems/rellenoiiuminacionysombreado/gouraud-view.fxml", "Gouraud", event);
    }

    @FXML
    private void onPhong(ActionEvent event) {
        abrirVentana("/com/madesystems/rellenoiiuminacionysombreado/phong-view.fxml", "Phong", event);
    }

    private void abrirVentana(String fxmlPath, String titulo, ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}





