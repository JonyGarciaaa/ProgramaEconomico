package com.example.model;

public class Gradientes {

    // Gradiente aritmético
    public static double vpGradiente(double g, double tasa, int periodos) {
        return g * ((Math.pow(1 + tasa, periodos) - tasa * periodos - 1)
                / (Math.pow(tasa, 2) * Math.pow(1 + tasa, periodos)));
    }
}
