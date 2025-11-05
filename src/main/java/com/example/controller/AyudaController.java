package com.example.controller;

import com.example.MainApp;

import javafx.fxml.FXML;

public class AyudaController {

    @FXML
    private void regresarMenu() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
