/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.act_unidad_2_ii_semestre.domain.services;

import co.edu.udec.act_unidad_2_ii_semestre.domain.model.Pago;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.Monto;

/**
 *
 * @author navid
 */
public class PagoService {
    public boolean validarMontoMinimo(Pago pago, Monto minimo) {
        return pago.getMonto().costo() >= minimo.costo();
    }
}
