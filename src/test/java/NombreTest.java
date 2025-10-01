
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.Nombre;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author navid
 */
public class NombreTest {
    
    @Test
    void debeCrearNombreValido() {
        var nombre = new Nombre("Juan");
        assertThat(nombre.nombre()).isEqualTo("Juan");
    }

    @Test
    void debeFallarNombreVacio() {
        assertThatThrownBy(() -> new Nombre(" "))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
