package cat.inspla.ra3.reserves;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServeiReservesTest {

    @Test
    void afegirRecursIncrementaLlista() {
        ServeiReserves servei = new ServeiReserves();
        servei.afegirRecurs(new Aula("A201", 30));
        assertEquals(1, servei.getRecursos().size(),
                "Després d'afegir un recurs, la mida ha de ser 1");
    }

    @Test
    void afegirRecursNulLlançaExcepcio() {
        ServeiReserves servei = new ServeiReserves();
        assertThrows(IllegalArgumentException.class,
                () -> servei.afegirRecurs(null),
                "Afegir null ha de llançar IllegalArgumentException");
    }

    @Test
    void comptarDisponiblesRetornaCorrectament() {
        ServeiReserves servei = new ServeiReserves();
        Aula aula1 = new Aula("A202", 20);
        Aula aula2 = new Aula("A203", 15);
        aula2.reservar();
        servei.afegirRecurs(aula1);
        servei.afegirRecurs(aula2);

        assertEquals(1, servei.comptarDisponibles(),
                "Només ha d'haver 1 recurs disponible");
    }

    @Test
    void buscarPerNomRetornaElRecursCorrect() {
        ServeiReserves servei = new ServeiReserves();
        Aula aula = new Aula("Informatica", 40);
        servei.afegirRecurs(aula);

        Reservable trobat = servei.buscarPerNom("informatica");
        assertNotNull(trobat, "Ha de trobar el recurs independentment de majúscules");
        assertEquals("Informatica", trobat.getNom());
    }

    @Test
    void calcularCostTotalSumaTots() {
        ServeiReserves servei = new ServeiReserves();
        // Aula: 2h × 12.0 = 24.0
        // Laboratori sense supervisió: 2h × 20.0 = 40.0
        // Total esperat: 64.0
        servei.afegirRecurs(new Aula("A301", 30));
        servei.afegirRecurs(new Laboratori("L101", 20, false));

        assertEquals(64.0, servei.calcularCostTotal(2),
                "El cost total de 2 hores ha de ser 64.0 €");
    }
}