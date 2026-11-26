package logika;

public class PrikazNapoveda implements IPrikaz {
    private final SeznamPrikazu prikazy;

    public PrikazNapoveda(SeznamPrikazu prikazy) {
        this.prikazy = prikazy;
    }

    @Override
    public String provedPrikaz(String... parametry) {
        return "Stanice Kotva. Zatím jde jen chodit. Laboratoř je zavřená, chce kartu.\n"
                + "Příkazy: " + prikazy.vratNazvy();
    }

    @Override
    public String getNazev() {
        return "napoveda";
    }
}
