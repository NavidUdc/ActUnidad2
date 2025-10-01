
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.NInoMatricula;
import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author navid
 */
public class NinoMatriculaTest {
       @Test
    void debeCrearMatriculaConValorUnico() {
        var matricula = new NInoMatricula();
        assertThat(matricula.matricula()).isNotNull();
    }

    @Test
    void dosMatriculasDistintasNoSonIguales() {
        var matricula1 = new NInoMatricula();
        var matricula2 = new NInoMatricula();

        assertThat(matricula1).isNotEqualTo(matricula2);
    }

    @Test
    void debeTenerToStringValido() {
        var matricula = new NInoMatricula();
        assertThat(matricula.toString()).contains("NinoMatricula");
    }
}
