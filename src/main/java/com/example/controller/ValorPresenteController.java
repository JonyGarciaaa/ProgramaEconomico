package com.example.controller;

import com.example.MainApp;
import com.example.model.ValorPresente;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ValorPresenteController {

    @FXML private TextField tfFuturo;
    @FXML private TextField tfTasa;
    @FXML private TextField tfPeriodos;
    @FXML private Label lbResultado;

    @FXML
    public void calcularVP() {
        try {
            double futuro = Double.parseDouble(tfFuturo.getText());
            double tasa = Double.parseDouble(tfTasa.getText());
            int periodos = Integer.parseInt(tfPeriodos.getText());
            double vp = ValorPresente.calcularVP(futuro, tasa, periodos);
            lbResultado.setText(String.format("Valor Presente: %.2f", vp));
        } catch (Exception e) {
            lbResultado.setText("Error en los datos");
        }
    }
    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
