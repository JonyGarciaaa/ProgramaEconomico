package com.example.model;

import java.util.ArrayList;
import java.util.List;

public class TIRMúltiple {
    private double[] flujos;

    public TIRMúltiple(double[] flujos) {
        this.flujos = flujos;
    }

    public List<Double> calcularTIRMúltiple() {
        List<Double> tirList = new ArrayList<>();
        // Método simple: busca raíces de la ecuación NPV=0
        // Se usan incrementos de 0.001 desde -0.9 a 2.0 para detectar cambios de signo
        double paso = 0.001;
        for (double i = -0.9; i <= 2.0; i += paso) {
            double npv = 0;
            for (int t = 0; t < flujos.length; t++) {
                npv += flujos[t] / Math.pow(1 + i, t);
            }
            if (Math.abs(npv) < 0.0001) tirList.add(i);
        }
        return tirList;
    }
}
