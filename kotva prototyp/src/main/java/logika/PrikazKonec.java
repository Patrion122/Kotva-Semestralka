package logika;

/**
 * Příkaz pro okamžité ukončení hry.
 */
public class PrikazKonec implements IPrikaz {
    private final Hra hra;

    public PrikazKonec(Hra hra) {
        this.hra = hra;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        hra.setKonec(true);
        return "Hra ukončena. Nic se neukládá.";
    }

    @Override
    public String getNazev() {
        return "konec";
    }
}
