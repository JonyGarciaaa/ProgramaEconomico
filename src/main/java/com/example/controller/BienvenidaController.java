package com.example.controller;

import com.example.MainApp;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class BienvenidaController {

    @FXML private Button btnContinuar;

    @FXML
    public void initialize() {
        btnContinuar.setOnAction(e -> MainApp.cambiarEscena("/fxml/menu.fxml"));
    }
}
