
import co.edu.udec.act_unidad_2_ii_semestre.domain.enums.EstadoMatricula_;
import co.edu.udec.act_unidad_2_ii_semestre.domain.model.Nino;
import co.edu.udec.act_unidad_2_ii_semestre.domain.services.CalculoCostoService;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.NInoMatricula;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.Nombre;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author navid
 */
public class CalculoCostoServiceTest {
    
    @Test
    void debeCalcularCostoMensualConConsumos(){
        // Arrange
        Nino nino = new Nino(
                new NInoMatricula("456"),
                new Nombre("María López"),
               EstadoMatricula_.ACTIVO
        );

        CalculoCostoService service = new CalculoCostoService(200_000, 10_000);
        // costo fijo = 200.000, costo por día = 10.000

        int diasConsumidos = 5;

        // Act
        double costo = service.calcularCostoMensual(nino, diasConsumidos);

        // Assert
        assertEquals(250_000, costo, 
                "El costo debe ser el fijo más el variable por días");
    }

    @Test
    void costoMensualDebeSerIgualAlFijoSiNoConsumeComidas(){
        // Arrange
        Nino nino = new Nino(
                new NInoMatricula("789"),
                new Nombre("Carlos Ruiz"),
                EstadoMatricula_.ACTIVO
        );

        CalculoCostoService service = new CalculoCostoService(200_000, 10_000);

        // Act
        double costo = service.calcularCostoMensual(nino, 0);

        // Assert
        assertEquals(200_000, costo, 
                "Si no consume comidas, solo aplica el costo fijo");
    }
}
