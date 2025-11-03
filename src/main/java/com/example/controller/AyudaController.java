package com.example.controller;

import com.example.MainApp;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.web.WebView;

public class AyudaController {

    @FXML private WebView webTeoria;
    @FXML private Button btnVolver;

    @FXML
    public void initialize() {
        String contenidoHTML = """
            <html>
                <body style='font-family: Arial; color:#0d47a1;'>
                    <h2>📘 Teoría Económica</h2>
                    <p><b>Interés Simple:</b> Se calcula solo sobre el capital inicial durante cada periodo.</p>
                    <p><b>Fórmula:</b> I = C × i × t</p>
                    <hr>
                    <p><b>Interés Compuesto:</b> Se calcula sobre el capital inicial y los intereses acumulados.</p>
                    <p><b>Fórmula:</b> M = C × (1 + i)<sup>t</sup></p>
                    <hr>
                    <p><b>Valor Futuro:</b> Permite conocer cuánto valdrá un monto invertido hoy en el futuro.</p>
                    <p><b>Fórmula:</b> VF = VP × (1 + i)<sup>t</sup></p>
                    <hr>
                    <p>💡 <i>Recuerda:</i> La tasa de interés (i) debe expresarse en forma decimal (por ejemplo, 10% = 0.10).</p>
                </body>
            </html>
        """;
        webTeoria.getEngine().loadContent(contenidoHTML);
    }

    @FXML
    public void volver() {
        MainApp.cambiarEscena("/fxml/menu.fxml");
    }
}
