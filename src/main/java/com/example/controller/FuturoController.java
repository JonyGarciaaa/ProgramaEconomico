package com.example.controller;

import com.example.MainApp;
import com.example.model.CalculadoraFuturo;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class FuturoController {

    @FXML private TextField txtValorPresente, txtTasa, txtTiempo;
    @FXML private Label lblResultado;

    @FXML
    public void calcular() {
        try {
            double VP = Double.parseDouble(txtValorPresente.getText());
            double i = Double.parseDouble(txtTasa.getText());
            double t = Double.parseDouble(txtTiempo.getText());

            double VF = CalculadoraFuturo.calcularValorFuturo(VP, i, t);
            lblResultado.setText(String.format("Valor Futuro: Q%.2f", VF));
        } catch (Exception ex) {
            lblResultado.setText("⚠️ Verifica los valores ingresados.");
        }
    }

    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
