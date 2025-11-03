package com.example.util;

import javafx.animation.FadeTransition;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Animaciones {

    public static void fadeTransition(Scene escenaActual, Scene nuevaEscena, Stage stage) {
        if (escenaActual != null) {
            FadeTransition fadeOut = new FadeTransition(Duration.millis(400), escenaActual.getRoot());
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);
            fadeOut.setOnFinished(e -> {
                stage.setScene(nuevaEscena);
                FadeTransition fadeIn = new FadeTransition(Duration.millis(400), nuevaEscena.getRoot());
                fadeIn.setFromValue(0.0);
                fadeIn.setToValue(1.0);
                fadeIn.play();
            });
            fadeOut.play();
        } else {
            stage.setScene(nuevaEscena);
            FadeTransition fadeIn = new FadeTransition(Duration.millis(400), nuevaEscena.getRoot());
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        }
    }
}
