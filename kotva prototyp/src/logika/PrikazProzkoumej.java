package logika;

public class PrikazProzkoumej implements IPrikaz {
    private final Hra hra;

    public PrikazProzkoumej(Hra hra) {
        this.hra = hra;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        return hra.getAktualni().vypis();
    }

    @Override
    public String getNazev() {
        return "prozkoumej";
    }
}
