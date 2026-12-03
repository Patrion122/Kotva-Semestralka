package logika;

/**
 * Příkaz pro výpis seznamu dostupných příkazů.
 */
public class PrikazPomoc implements IPrikaz {
    @Override
    public String provedPrikaz(String... parametry) {
        return "Příkazy: jdi, seber, poloz, prozkoumej, otevri, odlet, mluv, pomoc, konec.\n"
                + "Příkazy se píšou bez diakritiky. Na velikosti písmen nezáleží.";
    }

    @Override
    public String getNazev() {
        return "pomoc";
    }
}
