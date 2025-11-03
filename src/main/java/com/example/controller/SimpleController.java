package com.example.controller;

import com.example.MainApp;
import com.example.model.CalculadoraSimple;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SimpleController {
    @FXML private TextField txtCapital, txtTasa, txtTiempo;
    @FXML private Label lblResultado;

    @FXML
    public void calcular() {
        try {
            double C = Double.parseDouble(txtCapital.getText());
            double i = Double.parseDouble(txtTasa.getText());
            double t = Double.parseDouble(txtTiempo.getText());

            double I = CalculadoraSimple.calcularInteres(C, i, t);
            double M = CalculadoraSimple.calcularMonto(C, i, t);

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
