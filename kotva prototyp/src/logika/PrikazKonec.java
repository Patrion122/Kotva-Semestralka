package logika;

public class PrikazKonec implements IPrikaz {
    private final Hra hra;

    public PrikazKonec(Hra hra) {
        this.hra = hra;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        hra.setKonec(true);
        return "Hra ukončena.";
    }

    @Override
    public String getNazev() {
        return "konec";
    }
}
