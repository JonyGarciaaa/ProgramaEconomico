package com.example.controller;

import com.example.MainApp;
import com.example.model.Anualidades;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AnualidadesController {

    @FXML private TextField tfVP;
    @FXML private TextField tfTasa;
    @FXML private TextField tfPeriodos;
    @FXML private Label lbResultado;

    @FXML
    public void calcularAnualidad() {
        try {
            double vp = Double.parseDouble(tfVP.getText());
            double tasa = Double.parseDouble(tfTasa.getText());
            int periodos = Integer.parseInt(tfPeriodos.getText());
            double a = Anualidades.calcularAnualidad(vp, tasa, periodos);
            lbResultado.setText(String.format("Anualidad: %.2f", a));
        } catch (Exception e) {
            lbResultado.setText("Error en los datos");
        }
    }
    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
