package com.example.model;

public class ValorAnual {
    private double valorPresente;
    private double tasa;
    private int nPeriodos;

    public ValorAnual(double valorPresente, double tasa, int nPeriodos) {
        this.valorPresente = valorPresente;
        this.tasa = tasa;
        this.nPeriodos = nPeriodos;
    }

    public double calcularValorAnual() {
        return valorPresente * (tasa / (1 - Math.pow(1 + tasa, -nPeriodos)));
    }
}
