package com.example.controller;

import com.example.MainApp;
import com.example.model.VAN;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class VANController {

    @FXML private TextField tfTasa;
    @FXML private TextField tfFlujos; // separados por coma
    @FXML private Label lbResultado;

    @FXML
    public void calcularVAN() {
        try {
            double tasa = Double.parseDouble(tfTasa.getText());
            String[] parts = tfFlujos.getText().split(",");
            double[] flujos = new double[parts.length];
            for (int i = 0; i < parts.length; i++) {
                flujos[i] = Double.parseDouble(parts[i].trim());
            }
            double van = VAN.calcularVAN(tasa, flujos);
            lbResultado.setText(String.format("VAN: %.2f", van));
        } catch (Exception e) {
            lbResultado.setText("Error en los datos");
        }
    }
    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
