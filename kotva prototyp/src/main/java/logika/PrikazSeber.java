package logika;

/**
 * Příkaz pro sebrání věci z místnosti do batohu.
 */
public class PrikazSeber implements IPrikaz {
    private final Hra hra;

    public PrikazSeber(Hra hra) {
        this.hra = hra;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co mám sebrat?";
        }
        String nazev = parametry[0];
        Batoh batoh = hra.getBatoh();
        if (batoh.obsahuje(nazev)) {
            return "To už máš u sebe.";
        }
        Prostor aktualni = hra.getAktualni();
        Vec vec = aktualni.najdiVec(nazev);
        if (vec == null) {
            return "To tady není.";
        }
        if (!vec.jePrenositelna()) {
            return "To neuneseš.";
        }
        if (batoh.jePlny()) {
            return "Víc toho neuneseš. Maximum jsou 3 věci.";
        }
        aktualni.odeberVec(nazev);
        batoh.vloz(vec);
        return "Sebral jsi: " + nazev + ".\n" + batoh.vypis();
    }

    @Override
    public String getNazev() {
        return "seber";
    }
}
