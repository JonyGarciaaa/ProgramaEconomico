package com.example.controller;

import com.example.MainApp;
import com.example.model.GradienteGeometrico;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class GradienteGeometricoController {
    @FXML private TextField txtPrimerPago, txtTasaCrecimiento, txtTasaInteres, txtPeriodos;
    @FXML private Button btnCalcular, btnVolver;
    @FXML private Label lblResultado;

    @FXML
    public void initialize() {
        btnCalcular.setOnAction(e -> calcular());
        btnVolver.setOnAction(e -> MainApp.cambiarEscena("/fxml/menu.fxml"));
    }

    private void calcular() {
        try {
            double primerPago = Double.parseDouble(txtPrimerPago.getText());
            double tasaCrec = Double.parseDouble(txtTasaCrecimiento.getText()) / 100;
            double tasaInt = Double.parseDouble(txtTasaInteres.getText()) / 100;
            int periodos = Integer.parseInt(txtPeriodos.getText());

            GradienteGeometrico gg = new GradienteGeometrico(primerPago, tasaCrec, tasaInt, periodos);
            lblResultado.setText(String.format("Valor Futuro: %.2f", gg.calcularValorFuturo()));
        } catch (NumberFormatException ex) {
            lblResultado.setText("Ingrese valores válidos");
        }
    }
    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
