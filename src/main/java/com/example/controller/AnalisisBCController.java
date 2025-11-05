package com.example.controller;

import com.example.MainApp;
import com.example.model.AnalisisBC;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AnalisisBCController {
    @FXML private TextField txtBeneficios, txtCostos;
    @FXML private Button btnCalcular, btnVolver;
    @FXML private Label lblResultado;

    @FXML
    public void initialize() {
        btnCalcular.setOnAction(e -> calcular());
        btnVolver.setOnAction(e -> MainApp.cambiarEscena("/fxml/menu.fxml"));
    }

    private void calcular() {
        try {
            double b = Double.parseDouble(txtBeneficios.getText());
            double c = Double.parseDouble(txtCostos.getText());
            AnalisisBC abc = new AnalisisBC(b, c);
            lblResultado.setText(String.format("Relación B/C: %.2f", abc.calcularRelacionBC()));
        } catch (Exception ex) {
            lblResultado.setText("Ingrese todos los valores correctamente.");
        }
    }
    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
