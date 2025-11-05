package com.example.model;

public class TIRIncremental {
    private double[] flujosProyectoA;
    private double[] flujosProyectoB;

    public TIRIncremental(double[] a, double[] b) {
        this.flujosProyectoA = a;
        this.flujosProyectoB = b;
    }

    public double calcularTIRIncremental() {
        double[] incremental = new double[flujosProyectoA.length];
        for (int i = 0; i < flujosProyectoA.length; i++) {
            incremental[i] = flujosProyectoB[i] - flujosProyectoA[i];
        }
        TIR tir = new TIR(incremental);
        return tir.calcularTIR();
    }
}
