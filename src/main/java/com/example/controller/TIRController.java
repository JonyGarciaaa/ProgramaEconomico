package com.example.controller;

import com.example.MainApp;
import com.example.model.TIR;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TIRController {
    @FXML private TextField txtFlujos;
    @FXML private Button btnCalcular, btnVolver;
    @FXML private Label lblResultado;

    @FXML
    public void initialize() {
        btnCalcular.setOnAction(e -> calcular());
        btnVolver.setOnAction(e -> MainApp.cambiarEscena("/fxml/menu.fxml"));
    }

    private void calcular() {
        try {
            String[] partes = txtFlujos.getText().split(",");
            double[] flujos = new double[partes.length];
            for (int i = 0; i < partes.length; i++) {
                flujos[i] = Double.parseDouble(partes[i]);
            }
            TIR tir = new TIR(flujos);
            lblResultado.setText(String.format("TIR: %.4f%%", tir.calcularTIR()*100));
        } catch (Exception ex) {
            lblResultado.setText("Ingrese los flujos correctamente separados por coma.");
        }
    }
    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
