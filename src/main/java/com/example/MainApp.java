package com.example;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        cambiarEscena("/fxml/bienvenida.fxml"); // Escena inicial
        primaryStage.setTitle("Calculadora Económica FX");
        primaryStage.show();
    }

    /**
     * Cambia la escena actual del Stage principal.
     * @param fxml Ruta del archivo FXML desde resources, ej: "/fxml/menu.fxml"
     */
    public static void cambiarEscena(String fxml) {
        try {
            // Aseguramos que la ruta sea absoluta desde resources
            FXMLLoader loader = new FXMLLoader(MainApp.class.getResource(fxml));
            Scene scene = new Scene(loader.load());
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            System.err.println("No se pudo cargar el FXML: " + fxml);
            e.printStackTrace();
        } catch (NullPointerException e) {
            System.err.println("FXML no encontrado, revisa la ruta: " + fxml);
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
