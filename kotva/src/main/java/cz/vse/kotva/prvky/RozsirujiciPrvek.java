package cz.vse.kotva.prvky;

import cz.vse.kotva.logika.HerniPlan;
import cz.vse.kotva.logika.Prostor;

/**
 * Společný předek všech rozšiřujících prvků hry (postavy, kontejnery, rozvaděč).
 * <p>
 * Prvek stojí v jednom prostoru, nejde sebrat ani položit a hráč ho může prozkoumat.
 * Proměnlivý stav hry drží {@link HerniPlan}, prvek ho jen čte a mění.
 * Potomci: {@code Rozvadec}, {@code Kontejner} ({@code Truhla}, {@code Schranka})
 * a {@code Postava} ({@code Eva}, {@code Marek}).
 */
public abstract class RozsirujiciPrvek {

    private final String nazev;
    private final Prostor prostor;

    /**
     * @param nazev   název bez diakritiky, jak ho hráč píše
     * @param prostor prostor, ve kterém prvek stojí
     */
    protected RozsirujiciPrvek(String nazev, Prostor prostor) {
        this.nazev = nazev;
        this.prostor = prostor;
    }

    /**
     * @return název prvku bez diakritiky
     */
    public String getNazev() {
        return nazev;
    }

    /**
     * @return prostor, ve kterém prvek stojí
     */
    public Prostor getProstor() {
        return prostor;
    }

    /**
     * Reakce na příkaz {@code prozkoumej <prvek>}. Vrátí popis podle aktuálního stavu hry
     * a smí stav hry i změnit (např. rozvaděč uvolní pojistku).
     *
     * @param plan herní plán s aktuálním stavem hry
     * @return text, který hra vypíše
     */
    public abstract String prozkoumej(HerniPlan plan);

    @Override
    public String toString() {
        return nazev;
    }
}
