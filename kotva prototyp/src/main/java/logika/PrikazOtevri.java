package logika;

/**
 * Příkaz pro otevírání dveří laboratoře a schránky se vzorkem.
 */
public class PrikazOtevri implements IPrikaz {
    private final Hra hra;

    public PrikazOtevri(Hra hra) {
        this.hra = hra;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co mám otevřít?";
        }
        String cil = parametry[0];
        String misto = hra.getAktualni().getNazev();

        if (cil.equals("dvere") && misto.equals("prstenec")) {
            if (hra.jeLaboratorOtevrena()) {
                return "Dveře laboratoře už jsou otevřené.";
            }
            hra.setLaboratorOtevrena(true);
            return "Dveře laboratoře jsou otevřené.";
        }
        if (cil.equals("schranka") && misto.equals("laborator")) {
            hra.setProhra(true);
            hra.setKonec(true);
            return "Těsnění sykne. To, co mělo zůstat ve schránce, je v místnosti. Prohra.";
        }
        return "To otevřít nejde.";
    }

    @Override
    public String getNazev() {
        return "otevri";
    }
}
