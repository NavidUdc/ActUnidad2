/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects;

/**
 *
 * @author navid
 */
public record Nombre(String nombre){
    public Nombre{
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("El nombre no pued estar vacio");
    }

}
