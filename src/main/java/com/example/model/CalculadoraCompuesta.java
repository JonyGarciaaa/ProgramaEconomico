package com.example.model;

public class CalculadoraCompuesta {
    public static double calcularMonto(double capital, double tasa, double tiempo) {
        return capital * Math.pow(1 + tasa / 100, tiempo);
    }

    public static double calcularInteres(double capital, double tasa, double tiempo) {
        return calcularMonto(capital, tasa, tiempo) - capital;
    }
}
