
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.PagadorDni;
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
public class DniTest {
      @Test
    void debeCrearDniValido() {
        var dni = new PagadorDni("12345678");
        assertThat(dni.Dni()).isEqualTo("12345678");
    }

    @Test
    void debeFallarSiEsNulo() {
        assertThatThrownBy(() -> new PagadorDni(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("no puede ser nulo");
    }

    @Test
    void debeFallarSiEsVacio() {
        assertThatThrownBy(() -> new PagadorDni(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("no puede estar vacío");
    }

    @Test
    void debeFallarSiNoSonSoloDigitos() {
        assertThatThrownBy(() -> new PagadorDni("12AB567"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("debe contener solo dígitos");
    }

    @Test
    void dosDniConElMismoValorSonIguales() {
        var dni1 = new PagadorDni("12345678");
        var dni2 = new PagadorDni("12345678");

        assertThat(dni1).isEqualTo(dni2);
    }
}
