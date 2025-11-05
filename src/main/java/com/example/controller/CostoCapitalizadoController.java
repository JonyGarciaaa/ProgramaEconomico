package com.example.controller;

import com.example.MainApp;
import com.example.model.CostoCapitalizado;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CostoCapitalizadoController {
    @FXML private TextField txtCosto, txtTasa, txtPeriodos;
    @FXML private Button btnCalcular, btnVolver;
    @FXML private Label lblResultado;

    @FXML
    public void initialize() {
        btnCalcular.setOnAction(e -> calcular());
        btnVolver.setOnAction(e -> MainApp.cambiarEscena("/fxml/menu.fxml"));
    }

    private void calcular() {
        try {
            double costo = Double.parseDouble(txtCosto.getText());
            double tasa = Double.parseDouble(txtTasa.getText());
            int n = Integer.parseInt(txtPeriodos.getText());
            CostoCapitalizado cc = new CostoCapitalizado(costo, tasa, n);
            lblResultado.setText(String.format("Costo Capitalizado: %.2f", cc.calcularCostoCapitalizado()));
        } catch (Exception ex) {
            lblResultado.setText("Ingrese todos los valores correctamente.");
        }
    }
    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
