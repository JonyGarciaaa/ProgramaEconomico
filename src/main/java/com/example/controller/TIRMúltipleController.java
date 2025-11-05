package com.example.controller;

import java.util.List;

import com.example.MainApp;
import com.example.model.TIRMúltiple;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TIRMúltipleController {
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
            for (int i = 0; i < partes.length; i++) flujos[i] = Double.parseDouble(partes[i]);
            TIRMúltiple tir = new TIRMúltiple(flujos);
            List<Double> resultados = tir.calcularTIRMúltiple();
            if (resultados.isEmpty()) {
                lblResultado.setText("No se encontraron TIRs reales.");
            } else {
                StringBuilder sb = new StringBuilder("TIRs: ");
                for (double d : resultados) sb.append(String.format("%.4f%%, ", d*100));
                lblResultado.setText(sb.substring(0, sb.length()-2));
            }
        } catch (Exception ex) {
            lblResultado.setText("Ingrese los flujos correctamente separados por coma.");
        }
    }
    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
