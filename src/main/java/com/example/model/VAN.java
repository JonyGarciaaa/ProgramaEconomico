package com.example.model;

public class VAN {

    // VAN de flujo de caja
    public static double calcularVAN(double tasa, double[] flujos) {
        double van = 0;
        for (int t = 0; t < flujos.length; t++) {
            van += flujos[t] / Math.pow(1 + tasa, t + 1);
        }
        return van;
    }
}
