package logika;

/**
 * Příkaz pro rozhovor s postavou v aktuálním prostoru.
 */
public class PrikazMluv implements IPrikaz {
    private final Hra hra;

    public PrikazMluv(Hra hra) {
        this.hra = hra;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "S kým mám mluvit?";
        }
        String jmeno = parametry[0];
        Postava marek = hra.getMarek();
        if (marek == null || !marek.getJmeno().equals(jmeno)) {
            return "Takovou postavu tu nevidíš.";
        }
        if (!marek.getProstor().equals(hra.getAktualni())) {
            return "Marek tu není.";
        }
        return marek.getHlaska();
    }

    @Override
    public String getNazev() {
        return "mluv";
    }
}
