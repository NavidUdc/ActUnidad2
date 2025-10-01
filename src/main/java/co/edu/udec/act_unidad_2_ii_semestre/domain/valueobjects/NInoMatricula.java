/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects;

import java.util.UUID;

/**
 *
 * @author navid
 */
public record NInoMatricula (String matricula) {
      public NInoMatricula() { 
          this(UUID.randomUUID().toString()); 
      
      }
}
