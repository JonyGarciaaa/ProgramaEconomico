package com.example.model;

public class TIR {
    private double[] flujos;

    public TIR(double[] flujos) {
        this.flujos = flujos;
    }

    public double calcularTIR() {
        double tir = 0.1; // valor inicial
        double tol = 0.00001;
        double npv;
        do {
            npv = 0;
            for (int t = 0; t < flujos.length; t++) {
                npv += flujos[t] / Math.pow(1 + tir, t);
            }
            tir += 0.0001 * (npv > 0 ? 1 : -1);
        } while (Math.abs(npv) > tol);
        return tir;
    }
}
