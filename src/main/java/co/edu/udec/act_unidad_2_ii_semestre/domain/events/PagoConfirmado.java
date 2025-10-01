/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package co.edu.udec.act_unidad_2_ii_semestre.domain.events;

import java.time.Instant;

/**
 *
 * @author navid
 */
public record PagoConfirmado(String PagoId, Instant fecha) {

}
