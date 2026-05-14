package cat.inspla.ra3.reserves;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ServeiReservesOptimitzacioTest {

    @Test
    void recursosOrdenatsPerNomRetornaCopiaOrdenada() {
        ServeiReserves servei = new ServeiReserves();
        // Afegits en ordre desordenat
        servei.afegirRecurs(new Aula("Zebra", 10));
        servei.afegirRecurs(new Aula("Alfa", 10));
        servei.afegirRecurs(new Aula("Mig", 10));

        List<Reservable> ordenats = servei.obtenirRecursosOrdenatsPerNom();

        assertEquals("Alfa", ordenats.get(0).getNom());
        assertEquals("Mig",  ordenats.get(1).getNom());
        assertEquals("Zebra", ordenats.get(2).getNom());
    }

    @Test
    void recursosOrdenatsNoModificaLlistaOriginal() {
        ServeiReserves servei = new ServeiReserves();
        servei.afegirRecurs(new Aula("Zebra", 10));
        servei.afegirRecurs(new Aula("Alfa", 10));

        servei.obtenirRecursosOrdenatsPerNom();

        // L'ordre original ha de continuar sent el d'inserció
        assertEquals("Zebra", servei.getRecursos().get(0).getNom(),
                "La llista original no ha de quedar alterada");
        assertEquals("Alfa",  servei.getRecursos().get(1).getNom());
    }

    @Test
    void generarInformeInclouNomTipusIEstatDisponible() {
        ServeiReserves servei = new ServeiReserves();
        servei.afegirRecurs(new Aula("A401", 30));

        String informe = servei.generarInformeRecursos();

        assertTrue(informe.contains("A401"),      "L'informe ha de contenir el nom");
        assertTrue(informe.contains("AULA"),      "L'informe ha de contenir el tipus");
        assertTrue(informe.contains("Disponible"),"L'informe ha d'indicar l'estat Disponible");
    }

    @Test
    void generarInformeInclouEstatReservat() {
        ServeiReserves servei = new ServeiReserves();
        Aula aula = new Aula("A402", 30);
        aula.reservar();
        servei.afegirRecurs(aula);

        String informe = servei.generarInformeRecursos();

        assertTrue(informe.contains("Reservat"),
                "L'informe ha d'indicar l'estat Reservat per a recursos no disponibles");
    }
}