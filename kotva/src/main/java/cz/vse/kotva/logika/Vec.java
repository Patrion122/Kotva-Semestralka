package cz.vse.kotva.logika;

import java.util.function.Supplier;

/**
 * Věc ve hře. Buď přenosná (hráč ji může sebrat do batohu a položit),
 * nebo pevná (patří k místnosti, sebrat ani položit nejde).
 * <p>
 * Popis pro příkaz {@code prozkoumej} se získává přes {@link Supplier}, takže
 * pevná věc může mít popis závislý na aktuálním stavu hry (např. dveře nebo panel).
 */
public class Vec {

    private final String nazev;
    private final String tvar;
    private final boolean prenosna;
    private final Supplier<String> popis;

    /**
     * Vytvoří přenosnou věc s neměnným popisem.
     *
     * @param nazev název bez diakritiky, jak ho hráč píše
     * @param tvar  tvar pro větu „Sebral jsi …“ / „Položil jsi …“
     * @param popis text pro příkaz {@code prozkoumej}
     */
    public Vec(String nazev, String tvar, String popis) {
        this.nazev = nazev;
        this.tvar = tvar;
        this.prenosna = true;
        this.popis = () -> popis;
    }

    /**
     * Vytvoří pevnou (nepřenosnou) věc s popisem, který se může měnit podle stavu hry.
     *
     * @param nazev název bez diakritiky, jak ho hráč píše
     * @param popis dodavatel aktuálního popisu pro příkaz {@code prozkoumej}
     */
    public Vec(String nazev, Supplier<String> popis) {
        this.nazev = nazev;
        this.tvar = nazev;
        this.prenosna = false;
        this.popis = popis;
    }

    /**
     * @return název věci bez diakritiky
     */
    public String getNazev() {
        return nazev;
    }

    /**
     * @return tvar názvu pro větu „Sebral jsi …“ / „Položil jsi …“
     */
    public String getTvar() {
        return tvar;
    }

    /**
     * @return {@code true}, pokud jde věc sebrat do batohu
     */
    public boolean isPrenosna() {
        return prenosna;
    }

    /**
     * @return aktuální popis věci pro příkaz {@code prozkoumej}
     */
    public String getPopis() {
        return popis.get();
    }

    @Override
    public String toString() {
        return nazev;
    }
}
