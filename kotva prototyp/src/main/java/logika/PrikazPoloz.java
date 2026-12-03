package logika;

/**
 * Příkaz pro položení věci z batohu do aktuální místnosti.
 */
public class PrikazPoloz implements IPrikaz {
    private final Hra hra;

    public PrikazPoloz(Hra hra) {
        this.hra = hra;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co mám položit?";
        }
        String nazev = parametry[0];
        Vec vec = hra.getBatoh().odeber(nazev);
        if (vec == null) {
            return "To u sebe nemáš.";
        }
        hra.getAktualni().vlozVec(vec);
        return "Položil jsi: " + nazev + ".\n" + hra.getBatoh().vypis();
    }

    @Override
    public String getNazev() {
        return "poloz";
    }
}
