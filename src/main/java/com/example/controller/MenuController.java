package com.example.controller;

import com.example.MainApp;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MenuController {
    @FXML private Button btnSimple, btnCompuesto, btnFuturo, btnAyuda;

    @FXML
    public void initialize() {
        btnSimple.setOnAction(e -> MainApp.cambiarEscena("/fxml/simple.fxml"));
        btnCompuesto.setOnAction(e -> MainApp.cambiarEscena("/fxml/compuesto.fxml"));
        btnFuturo.setOnAction(e -> MainApp.cambiarEscena("/fxml/futuro.fxml"));
        btnAyuda.setOnAction(e -> MainApp.cambiarEscena("/fxml/ayuda.fxml"));
    }
}
