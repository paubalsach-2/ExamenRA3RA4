package cat.inspla.ra3.reserves;

/**
 * Representa una aula reservable dins el sistema de gestió d'espais.
 *
 * <p>Una {@code Aula} és un recurs de tipus {@link TipusRecurs#AULA} que
 * s'identifica per un nom únic i té una capacitat màxima de persones. Inicialment
 * es troba disponible i es pot reservar o alliberar en qualsevol moment.</p>
 *
 * <p>El cost de reserva es calcula a raó de <strong>12,00 €/hora</strong>.</p>
 *
 * <p>Exemple d'ús:</p>
 * <pre>{@code
 * Aula aula = new Aula("A101", 30);
 * double cost = aula.calcularCostReserva(2); // 24.0
 * aula.reservar();
 * }</pre>
 *
 * @see Reservable
 * @see Laboratori
 * @see TipusRecurs
 */
public class Aula implements Reservable {
    private final String nom;
    private final int capacitat;
    private boolean disponible;

    /**
     * Crea una nova aula amb el nom i la capacitat indicats.
     *
     * <p>L'aula queda disponible ({@code estaDisponible() == true}) des del
     * moment de la creació.</p>
     *
     * @param nom      el nom de l'aula; no pot ser {@code null} ni estar en blanc
     * @param capacitat el nombre màxim de persones; ha de ser un valor positiu (> 0)
     * @throws IllegalArgumentException si {@code nom} és {@code null} o en blanc,
     *                                  o si {@code capacitat} és menor o igual a zero
     */
    public Aula(String nom, int capacitat) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("El nom de l'aula és obligatori");
        }
        if (capacitat <= 0) {
            throw new IllegalArgumentException("La capacitat ha de ser positiva");
        }
        this.nom = nom;
        this.capacitat = capacitat;
        this.disponible = true;
    }

    @Override
    public String getNom() { return nom; }

    @Override
    public TipusRecurs getTipus() { return TipusRecurs.AULA; }

    @Override
    public int getCapacitat() { return capacitat; }

    @Override
    public boolean estaDisponible() { return disponible; }

    /**
     * Reserva l'aula, canviant el seu estat a no disponible.
     *
     * <p>Només es pot reservar una aula que estigui disponible. Si es
     * crida sobre una aula ja reservada, es llança una excepció.</p>
     *
     * @throws IllegalStateException si l'aula ja es troba reservada
     */
    @Override
    public void reservar() {
        if (!disponible) {
            throw new IllegalStateException("El recurs ja està reservat");
        }
        disponible = false;
    }

    /**
     * Allibera l'aula, tornant-la a l'estat disponible.
     *
     * <p>No té cap efecte si l'aula ja estava disponible.</p>
     */
    @Override
    public void alliberar() { disponible = true; }

    /**
     * Calcula el cost de reservar l'aula durant un nombre d'hores determinat.
     *
     * <p>La tarifa base és de <strong>12,00 €/hora</strong>:</p>
     * <pre>
     *   cost = hores × 12.0
     * </pre>
     *
     * @param hores el nombre d'hores de la reserva; ha de ser positiu (> 0)
     * @return el cost total en euros
     * @throws IllegalArgumentException si {@code hores} és menor o igual a zero
     */
    @Override
    public double calcularCostReserva(int hores) {
        validarHores(hores);
        return hores * 12.0;
    }

    /**
     * Valida que el nombre d'hores sigui positiu.
     *
     * <p>Aquest mètode és protegit perquè les subclasses (com {@link Laboratori})
     * el puguin reutilitzar sense duplicar la lògica de validació.</p>
     *
     * @param hores el nombre d'hores a validar
     * @throws IllegalArgumentException si {@code hores} és menor o igual a zero
     */
    protected void validarHores(int hores) {
        if (hores <= 0) {
            throw new IllegalArgumentException("Les hores han de ser positives");
        }
    }
}