package cat.inspla.ra3.reserves;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class AulaTest {

    @Test
    void calcularCostReservaAmbHoresValides() {
        Aula aula = new Aula("A101", 30);
        assertEquals(24.0, aula.calcularCostReserva(2),
                "2 hores × 12.0 €/h han de donar 24.0 €");
    }

    @Test
    void crearAulaAmbCapacitatInvalidaLlançaExcepcio() {
        assertThrows(IllegalArgumentException.class,
                () -> new Aula("A102", 0),
                "La capacitat 0 ha de llançar IllegalArgumentException");
    }

    @Test
    void crearAulaAmbNomBuitLlançaExcepcio() {
        assertThrows(IllegalArgumentException.class,
                () -> new Aula("   ", 20),
                "Un nom en blanc ha de llançar IllegalArgumentException");
    }

    @Test
    void reservarAulaCanviaEstatANoDisponible() {
        Aula aula = new Aula("A103", 25);
        assertTrue(aula.estaDisponible(), "L'aula ha d'estar disponible inicialment");
        aula.reservar();
        assertFalse(aula.estaDisponible(), "L'aula ha d'estar no disponible després de reservar");
    }

    @ParameterizedTest(name = "{0} hores → {1} €")
    @CsvSource({
            "1, 12.0",
            "2, 24.0",
            "5, 60.0"
    })
    void calcularCostReservaParametritzat(int hores, double costEsperat) {
        Aula aula = new Aula("A104", 30);
        assertEquals(costEsperat, aula.calcularCostReserva(hores),
                "El cost per " + hores + " hora/es ha de ser " + costEsperat + " €");
    }
}