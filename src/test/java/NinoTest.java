
import co.edu.udec.act_unidad_2_ii_semestre.domain.enums.EstadoMatricula_;
import co.edu.udec.act_unidad_2_ii_semestre.domain.exceptions.NinoException;
import co.edu.udec.act_unidad_2_ii_semestre.domain.model.Nino;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.NInoMatricula;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.Nombre;
import java.time.LocalDate;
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
public class NinoTest {
    

    @Test
    void debeCrearNinoConNombreYEstadoPorDefectoActivo() {
        Nino nino = new Nino(
                new NInoMatricula("M001"),
                new Nombre("Carlos Pérez"),
                null // Estado nulo asi q debería quedar ACTIVO
        );

        assertThat(nino.getNombre().nombre()).isEqualTo("Carlos Pérez");
        assertThat(nino.getEstado()).isEqualTo(EstadoMatricula_.ACTIVO);
    }

    @Test
    void debeLanzarExcepcionSiSeCreaConNombreNulo() {
        assertThatThrownBy(() -> new Nino(
                new NInoMatricula("M002"),
                null,
                EstadoMatricula_.ACTIVO
        )).isInstanceOf(NinoException.class)
          .hasMessageContaining("El nombre no puede ser nulo");
    }

    @Test
    void debeActualizarElNombreCorrectamente() {
        Nino nino = new Nino(
                new NInoMatricula("M003"),
                new Nombre("Ana Torres"),
                EstadoMatricula_.ACTIVO
        );

        nino.actualizarNombre(new Nombre("Ana María Torres"));

        assertThat(nino.getNombre().nombre()).isEqualTo("Ana María Torres");
    }

    @Test
    void debeLanzarExcepcionAlActualizarNombreNulo() {
        Nino nino = new Nino(
                new NInoMatricula("M004"),
                new Nombre("Pedro Gómez"),
                EstadoMatricula_.ACTIVO
        );

        assertThatThrownBy(() -> nino.actualizarNombre(null))
                .isInstanceOf(NinoException.class)
                .hasMessageContaining("Nombre inválido");
    }

    @Test
    void debeCambiarEstadoCorrectamente() {
        Nino nino = new Nino(
                new NInoMatricula("M005"),
                new Nombre("Lucía Fernández"),
                EstadoMatricula_.ACTIVO
        );

        nino.cambiarEstado(EstadoMatricula_.BAJA);

        assertThat(nino.getEstado()).isEqualTo(EstadoMatricula_.BAJA);
    }

    @Test
    void debeLanzarExcepcionAlCambiarEstadoNulo() {
        Nino nino = new Nino(
                new NInoMatricula("M006"),
                new Nombre("Mateo Ruiz"),
                EstadoMatricula_.ACTIVO
        );

        assertThatThrownBy(() -> nino.cambiarEstado(null))
                .isInstanceOf(NinoException.class)
                .hasMessageContaining("Estado inválido");
    }
}
