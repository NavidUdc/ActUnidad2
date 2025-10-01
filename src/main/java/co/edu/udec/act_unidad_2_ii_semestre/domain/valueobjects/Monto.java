/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects;

/**
 *
 * @author navid
 */
public record Monto (double costo) {
    
    public Monto{
        if (costo < 0)
            throw new IllegalArgumentException("El costo no puede ser menor a 0");
    }
    
}
