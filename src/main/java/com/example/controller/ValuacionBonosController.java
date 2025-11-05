package com.example.controller;

import com.example.MainApp;
import com.example.model.ValuacionBonos;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ValuacionBonosController {
    @FXML private TextField txtValorNominal, txtTasaCupon, txtTasaMercado, txtPeriodos;
    @FXML private Button btnCalcular, btnVolver;
    @FXML private Label lblResultado;

    @FXML
    public void initialize() {
        btnCalcular.setOnAction(e -> calcular());
        btnVolver.setOnAction(e -> MainApp.cambiarEscena("/fxml/menu.fxml"));
    }

    private void calcular() {
        try {
            double vn = Double.parseDouble(txtValorNominal.getText());
            double tc = Double.parseDouble(txtTasaCupon.getText());
            double tm = Double.parseDouble(txtTasaMercado.getText());
            int n = Integer.parseInt(txtPeriodos.getText());
            ValuacionBonos vb = new ValuacionBonos(vn, tc, tm, n);
            lblResultado.setText(String.format("Valor del Bono: %.2f", vb.calcularValorBono()));
        } catch (Exception ex) {
            lblResultado.setText("Ingrese todos los valores correctamente.");
        }
    }
    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
