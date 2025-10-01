/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.act_unidad_2_ii_semestre.domain.services;

import co.edu.udec.act_unidad_2_ii_semestre.domain.model.Nino;

/**
 *
 * @author navid
 */
public class CalculoCostoService {
        private final double costoFijoMensual;
    private final double costoPorDia;

    public CalculoCostoService(double costoFijoMensual, double costoPorDia) {
        this.costoFijoMensual = costoFijoMensual;
        this.costoPorDia = costoPorDia;
    }

    public double calcularCostoMensual(Nino nino, int diasConsumidos) {
        return costoFijoMensual + (costoPorDia * diasConsumidos);
    }
}
