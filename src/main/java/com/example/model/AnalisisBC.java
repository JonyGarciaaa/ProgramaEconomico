package com.example.model;

public class AnalisisBC {
    private double beneficios;
    private double costos;

    public AnalisisBC(double beneficios, double costos) {
        this.beneficios = beneficios;
        this.costos = costos;
    }

    public double calcularRelacionBC() {
        if (costos == 0) return 0;
        return beneficios / costos;
    }
}
