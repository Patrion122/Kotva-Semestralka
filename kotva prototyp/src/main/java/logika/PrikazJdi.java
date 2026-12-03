package logika;

/**
 * Příkaz pro přesun hráče do sousedního prostoru.
 */
public class PrikazJdi implements IPrikaz {
    private final Hra hra;

    public PrikazJdi(Hra hra) {
        this.hra = hra;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Zadej, kam mám jít.";
        }
        String kam = parametry[0];
        Prostor soused = hra.getAktualni().vratSouseda(kam);
        if (soused == null) {
            return "Tam se odsud nedá jít.";
        }
        if (kam.equals("laborator") && !hra.jeLaboratorOtevrena()) {
            return "Dveře laboratoře jsou zavřené.";
        }
        hra.setAktualni(soused);
        return soused.vypis();
    }

    @Override
    public String getNazev() {
        return "jdi";
    }
}
