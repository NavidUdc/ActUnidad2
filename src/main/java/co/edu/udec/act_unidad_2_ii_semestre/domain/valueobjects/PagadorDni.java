/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects;

/**
 *
 * @author navid
 */
public record PagadorDni (String Dni) {
    public PagadorDni {
        if(Dni.isBlank() || Dni == null)
            throw new IllegalArgumentException("El dni no puede estar vacio");
    }
    
}
