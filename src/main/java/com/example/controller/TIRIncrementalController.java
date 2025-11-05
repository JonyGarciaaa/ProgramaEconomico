package com.example.controller;

import com.example.MainApp;
import com.example.model.TIRIncremental;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TIRIncrementalController {
    @FXML private TextField txtA, txtB;
    @FXML private Button btnCalcular, btnVolver;
    @FXML private Label lblResultado;

    @FXML
    public void initialize() {
        btnCalcular.setOnAction(e -> calcular());
        btnVolver.setOnAction(e -> MainApp.cambiarEscena("/fxml/menu.fxml"));
    }

    private void calcular() {
        try {
            String[] partesA = txtA.getText().split(",");
            String[] partesB = txtB.getText().split(",");
            double[] a = new double[partesA.length];
            double[] b = new double[partesB.length];
            for (int i = 0; i < partesA.length; i++) a[i] = Double.parseDouble(partesA[i]);
            for (int i = 0; i < partesB.length; i++) b[i] = Double.parseDouble(partesB[i]);
            TIRIncremental tirInc = new TIRIncremental(a, b);
            lblResultado.setText(String.format("TIR Incremental: %.4f%%", tirInc.calcularTIRIncremental()*100));
        } catch (Exception ex) {
            lblResultado.setText("Ingrese correctamente los flujos de ambos proyectos.");
        }
    }
    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
