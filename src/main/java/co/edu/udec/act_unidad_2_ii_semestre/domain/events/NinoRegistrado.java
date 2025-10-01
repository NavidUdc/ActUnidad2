/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.act_unidad_2_ii_semestre.domain.events;

import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.NInoMatricula;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.Nombre;
import java.time.Instant;

/**
 *
 * @author navid
 */
public record NinoRegistrado( NInoMatricula ninoMatricula,Nombre nombre,Instant fechaRegistro){
    public NinoRegistrado {
        if (ninoMatricula== null || nombre == null) {
            throw new IllegalArgumentException("se requiere la matricula y Nombre");
        }
        if (fechaRegistro == null) fechaRegistro = Instant.now();
    }
}
