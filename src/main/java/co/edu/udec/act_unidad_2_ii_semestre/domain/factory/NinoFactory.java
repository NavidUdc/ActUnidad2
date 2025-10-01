/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.act_unidad_2_ii_semestre.domain.factory;

import co.edu.udec.act_unidad_2_ii_semestre.domain.enums.EstadoMatricula_;
import co.edu.udec.act_unidad_2_ii_semestre.domain.events.NinoRegistrado;
import co.edu.udec.act_unidad_2_ii_semestre.domain.model.Nino;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.NInoMatricula;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.Nombre;
import java.time.Instant;

/**
 *
 * @author navid
 */
public class NinoFactory {
     public static RegistroResult crearConEvento(Nombre nombre) {
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre del niño es obligatorio");
        }

        var id = new NInoMatricula();
        var nino = new Nino(id, nombre, EstadoMatricula_.ACTIVO);
        var evento = new NinoRegistrado(id, nombre, Instant.now());

        return new RegistroResult(nino, evento);
    }

    /**
     * Pequeño DTO para devolver tanto la entidad como el evento.
     */
    public record RegistroResult(Nino nino, NinoRegistrado evento) {}
}
