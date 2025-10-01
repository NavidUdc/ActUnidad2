/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.act_unidad_2_ii_semestre.domain.model;

import co.edu.udec.act_unidad_2_ii_semestre.domain.exceptions.PagadorException;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.Nombre;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.PagadorDni;

/**
 *
 * @author navid
 */
public class Pagador {
    private final PagadorDni dni;
    private Nombre nombre;
    private String telefono;

    public Pagador(PagadorDni id, Nombre nombre, String telefono) {
        if (nombre == null) throw new PagadorException("El nombre del pagador es obligatorio");
        if (telefono == null || telefono.isBlank()) throw new PagadorException("Teléfono inválido");
        this.dni = id;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public void actualizarTelefono(String nuevoTelefono) {
        if (nuevoTelefono == null || nuevoTelefono.isBlank())
            throw new PagadorException("Teléfono inválido");
        this.telefono = nuevoTelefono;
    }

    public PagadorDni getId() { return dni; }
    public Nombre getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
}
