package com.example.model;

public class ValuacionBonos {
    private double valorNominal;
    private double tasaCupón;
    private double tasaMercado;
    private int nPeriodos;

    public ValuacionBonos(double valorNominal, double tasaCupón, double tasaMercado, int nPeriodos) {
        this.valorNominal = valorNominal;
        this.tasaCupón = tasaCupón;
        this.tasaMercado = tasaMercado;
        this.nPeriodos = nPeriodos;
    }

    public double calcularValorBono() {
        double valor = 0;
        for (int t = 1; t <= nPeriodos; t++) {
            valor += (valorNominal * tasaCupón) / Math.pow(1 + tasaMercado, t);
        }
        valor += valorNominal / Math.pow(1 + tasaMercado, nPeriodos);
        return valor;
    }
}
