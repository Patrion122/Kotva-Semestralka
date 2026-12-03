package logika;

/**
 * Příkaz pro odlet záchranným člunem ze stanice Kotva.
 */
public class PrikazOdlet implements IPrikaz {
    private final Hra hra;

    public PrikazOdlet(Hra hra) {
        this.hra = hra;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        if (!hra.getAktualni().getNazev().equals("clun")) {
            return "Odletět můžeš jen ze svého člunu.";
        }
        if (hra.jeLaboratorOtevrena()) {
            hra.setVyhra(true);
            hra.setKonec(true);
            return "Svorka je volná. Odlepíš se od stanice Kotva. Vyhrál jsi.";
        }
        return "Karanténní svorka člun drží. Poplach z laboratoře pořád běží.";
    }

    @Override
    public String getNazev() {
        return "odlet";
    }
}
