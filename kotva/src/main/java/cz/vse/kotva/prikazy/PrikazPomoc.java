package cz.vse.kotva.prikazy;

/**
 * Příkaz {@code pomoc}: vypíše seznam všech příkazů v pevném pořadí podle GDD.
 * Stav hry nemění.
 */
public class PrikazPomoc implements IPrikaz {

    /** Přesný text podle GDD; pořadí nezávisí na pořadí registrace příkazů. */
    private static final String TEXT =
            "Příkazy: jdi, seber, poloz, prozkoumej, precist, pouzij, otevri, mluv, dej, zadej, odlet, "
                    + "napoveda, pomoc, uloz, nacti, konec.\n"
                    + "Příkazy se píšou bez diakritiky. Na velikosti písmen nezáleží.";

    /**
     * @param parametry žádné
     * @return dva řádky nápovědy k příkazům
     */
    @Override
    public String provedPrikaz(String... parametry) {
        return TEXT;
    }

    @Override
    public String getNazev() {
        return "pomoc";
    }

    @Override
    public int getMaxParametru() {
        return 0;
    }
}
