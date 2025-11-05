package com.example.model;

public class CostoCapitalizado {
    private double costoInicial;
    private double tasa;
    private int nPeriodos;

    public CostoCapitalizado(double costoInicial, double tasa, int nPeriodos) {
        this.costoInicial = costoInicial;
        this.tasa = tasa;
        this.nPeriodos = nPeriodos;
    }

    public double calcularCostoCapitalizado() {
        return costoInicial * Math.pow(1 + tasa, nPeriodos);
    }
}
