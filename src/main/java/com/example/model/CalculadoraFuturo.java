package com.example.model;

public class CalculadoraFuturo {
    public static double calcularValorFuturo(double valorPresente, double tasa, double tiempo) {
        return valorPresente * Math.pow(1 + tasa / 100, tiempo);
    }
}
