package com.example.model;

public class ValorPresente {

    // VP de un monto único
    public static double calcularVP(double futuro, double tasa, int periodos) {
        return futuro / Math.pow(1 + tasa, periodos);
    }

    // VP de anualidad ordinaria
    public static double calcularVPAnualidad(double pago, double tasa, int periodos) {
        return pago * (1 - Math.pow(1 + tasa, -periodos)) / tasa;
    }
}
