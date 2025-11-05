package com.example.model;

public class Anualidades {

    // Anualidad ordinaria
    public static double calcularAnualidad(double vp, double tasa, int periodos) {
        return vp * (tasa / (1 - Math.pow(1 + tasa, -periodos)));
    }
}
