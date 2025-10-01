/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.act_unidad_2_ii_semestre.domain.model;

import co.edu.udec.act_unidad_2_ii_semestre.domain.enums.EstadoMatricula_;
import co.edu.udec.act_unidad_2_ii_semestre.domain.exceptions.NinoException;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.NInoMatricula;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.Nombre;

/**
 *
 * @author navid
 */
public class Nino {
    private final NInoMatricula matricula;
    private Nombre nombre;
    private EstadoMatricula_ estado;

    public Nino(NInoMatricula matricula, Nombre nombre, EstadoMatricula_ estado) {
        if (nombre == null) throw new NinoException("El nombre no puede ser nulo");
        this.matricula = matricula;
        this.nombre = nombre;
        this.estado = estado != null ? estado : EstadoMatricula_.ACTIVO;
    }

    public void actualizarNombre(Nombre nuevoNombre) {
        if (nuevoNombre == null) throw new NinoException("Nombre inválido");
        this.nombre = nuevoNombre;
    }

    public void cambiarEstado(EstadoMatricula_ nuevoEstado) {
        if (nuevoEstado == null) throw new NinoException("Estado inválido");
        this.estado = nuevoEstado;
    }

    public NInoMatricula getId() { return matricula; }
    public Nombre getNombre() { return nombre; }
    public EstadoMatricula_ getEstado() { return estado; }
}
