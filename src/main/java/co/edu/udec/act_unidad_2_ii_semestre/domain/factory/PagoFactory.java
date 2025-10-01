/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.act_unidad_2_ii_semestre.domain.factory;

import co.edu.udec.act_unidad_2_ii_semestre.domain.model.Pagador;
import co.edu.udec.act_unidad_2_ii_semestre.domain.model.Pago;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.Monto;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.PagoId;

/**
 *
 * @author navid
 */
public class PagoFactory {
     public static Pago crearPago(Pagador pagador, Monto monto) {
        return new Pago(new PagoId(), pagador, monto);
    }
}
