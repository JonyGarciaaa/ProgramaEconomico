package com.example.model;

public class GradienteGeometrico {
    private double primerPago;
    private double tasaCrecimiento;
    private double tasaInteres;
    private int periodos;

    public GradienteGeometrico(double primerPago, double tasaCrecimiento, double tasaInteres, int periodos) {
        this.primerPago = primerPago;
        this.tasaCrecimiento = tasaCrecimiento;
        this.tasaInteres = tasaInteres;
        this.periodos = periodos;
    }

    public double calcularValorFuturo() {
        if(tasaCrecimiento == tasaInteres) {
            return primerPago * periodos * Math.pow(1 + tasaInteres, periodos - 1);
        }
        return primerPago * (Math.pow(1 + tasaCrecimiento, periodos) - Math.pow(1 + tasaInteres, periodos)) / (tasaCrecimiento - tasaInteres);
    }
}
