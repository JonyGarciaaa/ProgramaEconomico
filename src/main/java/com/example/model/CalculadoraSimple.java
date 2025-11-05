package com.example.model;

public class CalculadoraSimple {
    public static double calcularInteres(double capital, double tasa, double tiempo) {
        return capital * (tasa / 100) * tiempo;
    }

    public static double calcularMonto(double capital, double tasa, double tiempo) {
        return capital + calcularInteres(capital, tasa, tiempo);
    }
}
