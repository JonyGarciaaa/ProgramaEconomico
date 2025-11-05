package com.example.controller;

import com.example.MainApp;
import com.example.model.ValorAnual;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ValorAnualController {
    @FXML private TextField txtValorPresente, txtTasa, txtPeriodos;
    @FXML private Button btnCalcular, btnVolver;
    @FXML private Label lblResultado;

    @FXML
    public void initialize() {
        btnCalcular.setOnAction(e -> calcular());
        btnVolver.setOnAction(e -> MainApp.cambiarEscena("/fxml/menu.fxml"));
    }

    private void calcular() {
        try {
            double vp = Double.parseDouble(txtValorPresente.getText());
            double tasa = Double.parseDouble(txtTasa.getText());
            int n = Integer.parseInt(txtPeriodos.getText());
            ValorAnual va = new ValorAnual(vp, tasa, n);
            lblResultado.setText(String.format("Valor Anual: %.2f", va.calcularValorAnual()));
        } catch (Exception ex) {
            lblResultado.setText("Ingrese todos los valores correctamente.");
        }
    }
    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
