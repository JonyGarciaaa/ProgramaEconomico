package com.example.controller;

import com.example.MainApp;
import com.example.model.CalculadoraCompuesta;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CompuestoController {

    @FXML private TextField txtCapital, txtTasa, txtTiempo;
    @FXML private Label lblResultado;

    @FXML
    public void calcular() {
        try {
            double C = Double.parseDouble(txtCapital.getText());
            double i = Double.parseDouble(txtTasa.getText());
            double t = Double.parseDouble(txtTiempo.getText());

            double M = CalculadoraCompuesta.calcularMonto(C, i, t);
            double I = M - C;

            lblResultado.setText(String.format("Interés: Q%.2f\nMonto Total: Q%.2f", I, M));
        } catch (Exception ex) {
            lblResultado.setText("⚠️ Verifica los valores ingresados.");
        }
    }

    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
