package logika;

/**
 * Příkaz pro prozkoumání místnosti, batohu nebo jedné věci.
 */
public class PrikazProzkoumej implements IPrikaz {
    private final Hra hra;

    public PrikazProzkoumej(Hra hra) {
        this.hra = hra;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return hra.getAktualni().vypis();
        }
        String nazev = parametry[0];
        if (nazev.equals("batoh")) {
            return hra.getBatoh().vypis();
        }
        // nejdřív hledá v batohu, potom v místnosti
        Vec vec = hra.getBatoh().najdi(nazev);
        if (vec == null) {
            vec = hra.getAktualni().najdiVec(nazev);
        }
        if (vec == null) {
            return "To tady nevidíš.";
        }
        return vec.getPopis();
    }

    @Override
    public String getNazev() {
        return "prozkoumej";
    }
}
