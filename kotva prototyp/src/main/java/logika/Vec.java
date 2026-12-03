package logika;

/**
 * Jedna věc na stanici. Přenosnou věc jde sebrat do batohu.
 */
public class Vec {
    private final String nazev;
    private final boolean prenositelna;
    private final String popis;

    public Vec(String nazev, boolean prenositelna, String popis) {
        this.nazev = nazev;
        this.prenositelna = prenositelna;
        this.popis = popis;
    }

    public String getNazev() {
        return nazev;
    }

    public boolean jePrenositelna() {
        return prenositelna;
    }

    public String getPopis() {
        return popis;
    }
}
