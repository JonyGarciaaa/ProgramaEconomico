package com.example.controller;

import com.example.MainApp;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MenuController {
    @FXML private Button btnSimple, btnCompuesto, btnFuturo, btnValorPresente, btnAnualidad;
    @FXML private Button btnGradArit, btnGradGeo, btnVAN, btnTIR, btnTIRInc, btnTIRMul;
    @FXML private Button btnCostoCap, btnValorAnual, btnBonos, btnBC, btnAyuda;

    @FXML
    public void initialize() {
        btnSimple.setOnAction(e -> MainApp.cambiarEscena("/fxml/simple.fxml"));
        btnCompuesto.setOnAction(e -> MainApp.cambiarEscena("/fxml/compuesto.fxml"));
        btnFuturo.setOnAction(e -> MainApp.cambiarEscena("/fxml/futuro.fxml"));
        btnValorPresente.setOnAction(e -> MainApp.cambiarEscena("/fxml/valorpresente.fxml"));
        btnAnualidad.setOnAction(e -> MainApp.cambiarEscena("/fxml/anualidad.fxml"));
        btnGradGeo.setOnAction(e -> MainApp.cambiarEscena("/fxml/gradientegeometrico.fxml"));
        btnVAN.setOnAction(e -> MainApp.cambiarEscena("/fxml/van.fxml"));
        btnTIR.setOnAction(e -> MainApp.cambiarEscena("/fxml/tir.fxml"));
        btnTIRInc.setOnAction(e -> MainApp.cambiarEscena("/fxml/tirincremental.fxml"));
        btnTIRMul.setOnAction(e -> MainApp.cambiarEscena("/fxml/tirmultiple.fxml"));
        btnCostoCap.setOnAction(e -> MainApp.cambiarEscena("/fxml/costocapitalizado.fxml"));
        btnValorAnual.setOnAction(e -> MainApp.cambiarEscena("/fxml/valoranual.fxml"));
        btnBonos.setOnAction(e -> MainApp.cambiarEscena("/fxml/bonos.fxml"));
        btnBC.setOnAction(e -> MainApp.cambiarEscena("/fxml/beneficiocosto.fxml"));
        btnAyuda.setOnAction(e -> MainApp.cambiarEscena("/fxml/ayuda.fxml"));
    }
}
