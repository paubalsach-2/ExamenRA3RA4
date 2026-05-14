# Projecte Reserves — RA3 i RA4

## Optimitzacions RA4

### 1. `obtenirRecursosOrdenatsPerNom()` — Bubble sort → TimSort

**Problema original**

La implementació inicial ordenava la llista amb un bubble sort manual: dos bucles imbricats que comparaven i intercanviaven elements un a un.

```java
// Implementació original (O(n²))
for (int i = 0; i < recursos.size() - 1; i++) {
    for (int j = 0; j < recursos.size() - 1 - i; j++) {
        if (recursos.get(j).getNom().compareToIgnoreCase(recursos.get(j + 1).getNom()) > 0) {
            Reservable temp = recursos.get(j);
            recursos.set(j, temp);           // modificava la llista original!
            recursos.set(j + 1, recursos.get(j));
        }
    }
}
```

Tenia dos problemes: complexitat **O(n²)** i **modificava la llista original** en lloc de retornar-ne una còpia.

**Implementació optimitzada**

```java
// Implementació nova (O(n log n))
public List<Reservable> obtenirRecursosOrdenatsPerNom() {
    List<Reservable> copia = new ArrayList<>(recursos);
    copia.sort(Comparator.comparing(r -> r.getNom().toLowerCase()));
    return copia;
}
```

| | Original | Optimitzada |
|---|---|---|
| Complexitat temporal | O(n²) | O(n log n) |
| Modifica llista original | Sí | No |
| Línies de codi | ~10 | 3 |

`List#sort` delega en el **TimSort** de la JDK, un algorisme híbrid (merge sort + insertion sort) que aprofita les subseqüències ja ordenades i és significativament més ràpid en dades reals.

**Proves que ho verifiquen**

- `recursosOrdenatsPerNomRetornaCopiaOrdenada` — comprova que l'ordre de retorn és alfabètic.
- `recursosOrdenatsNoModificaLlistaOriginal` — comprova que la llista interna manté l'ordre d'inserció.

---

### 2. `generarInformeRecursos()` — Concatenació de String → StringBuilder

**Problema original**

La implementació original acumulava el resultat concatenant `String` dins un bucle:

```java
// Implementació original
String informe = "";
for (Reservable recurs : recursos) {
    informe += recurs.getNom() + " - " + recurs.getTipus() + "\n";
}
```

En Java, `String` és immutable. Cada `+=` crea un **objecte nou** a la memòria heap i descarta l'anterior. Amb *n* recursos, es generen O(n) objectes intermedis i es copien O(n²) caràcters en total.

**Implementació optimitzada**

```java
// Implementació nova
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
```

| | Original | Optimitzada |
|---|---|---|
| Objectes String creats | O(n) | 1 |
| Còpies de caràcters | O(n²) | O(n) |
| Salt de línia portable | `\n` (Unix only) | `System.lineSeparator()` |

`StringBuilder` manté un buffer intern redimensionable. Els `append` acumulen fragments sense crear objectes intermedis; la cadena final es construeix una sola vegada amb `toString()`.

**Proves que ho verifiquen**

- `generarInformeInclouNomTipusIEstatDisponible` — comprova que l'informe conté el nom, el tipus i l'estat "Disponible".
- `generarInformeInclouEstatReservat` — comprova que l'informe reflecteix correctament l'estat "Reservat".