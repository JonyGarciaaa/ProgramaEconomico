package com.example.controller;

import com.example.MainApp;
import com.example.model.Gradientes;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class GradientesController {

    @FXML private TextField tfGradiente;
    @FXML private TextField tfTasa;
    @FXML private TextField tfPeriodos;
    @FXML private Label lbResultado;

    @FXML
    public void calcularGradiente() {
        try {
            double g = Double.parseDouble(tfGradiente.getText());
            double tasa = Double.parseDouble(tfTasa.getText());
            int periodos = Integer.parseInt(tfPeriodos.getText());
            double vp = Gradientes.vpGradiente(g, tasa, periodos);
            lbResultado.setText(String.format("VP del Gradiente Aritmético: %.2f", vp));
        } catch (Exception e) {
            lbResultado.setText("Error en los datos");
        }
    }

    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
