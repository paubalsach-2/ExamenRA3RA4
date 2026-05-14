package cat.inspla.ra3.reserves;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ServeiReserves {
    private final List<Reservable> recursos = new ArrayList<>();

    public void afegirRecurs(Reservable recurs) {
        if (recurs == null) {
            throw new IllegalArgumentException("El recurs no pot ser nul");
        }
        recursos.add(recurs);
    }

    public List<Reservable> getRecursos() {
        return Collections.unmodifiableList(recursos);
    }

    public double calcularCostTotal(int hores) {
        if (hores <= 0) {
            throw new IllegalArgumentException("Les hores han de ser positives");
        }
        double total = 0;
        for (Reservable recurs : recursos) {
            total += recurs.calcularCostReserva(hores);
        }
        return total;
    }

    public long comptarDisponibles() {
        return recursos.stream().filter(Reservable::estaDisponible).count();
    }

    public Reservable buscarPerNom(String nom) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("El nom de cerca és obligatori");
        }
        return recursos.stream()
                .filter(r -> r.getNom().equalsIgnoreCase(nom))
                .findFirst()
                .orElse(null);
    }

    /**
     * Retorna una còpia de la llista de recursos ordenada alfabèticament per nom
     * (sense distingir majúscules i minúscules) sense modificar la llista original.
     *
     * <p><strong>Optimització RA4:</strong> la implementació original usava bubble sort
     * manual (O(n²)). Ara s'utilitza {@link List#sort(Comparator)} amb
     * {@link String#compareToIgnoreCase}, que delega en el TimSort de la JDK (O(n log n))
     * i resulta en un codi molt més clar i concís.</p>
     *
     * @return llista nova amb els recursos ordenats per nom
     */
    public List<Reservable> obtenirRecursosOrdenatsPerNom() {
        List<Reservable> copia = new ArrayList<>(recursos);
        copia.sort(Comparator.comparing(r -> r.getNom().toLowerCase()));
        return copia;
    }

    /**
     * Genera un informe de text amb el nom, el tipus i l'estat de cada recurs.
     *
     * <p><strong>Optimització RA4:</strong> la implementació original concatenava
     * {@code String} dins un bucle, cosa que crea un objecte nou per iteració
     * (O(n²) en memòria). Ara s'utilitza {@link StringBuilder}, que acumula
     * els fragments en un buffer i construeix la cadena final una sola vegada.</p>
     *
     * @return cadena de text amb una línia per recurs
     */
    public String generarInformeRecursos() {
        StringBuilder sb = new StringBuilder();
        for (Reservable recurs : recursos) {
            sb.append(recurs.getNom())
                    .append(" - ")
                    .append(recurs.getTipus())
                    .append(" - ")
                    .append(recurs.estaDisponible() ? "Disponible" : "Reservat")
                    .append(System.lineSeparator());
        }
        return sb.toString();
    }
}