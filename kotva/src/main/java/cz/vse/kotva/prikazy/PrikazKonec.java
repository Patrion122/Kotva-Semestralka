package cz.vse.kotva.prikazy;

import cz.vse.kotva.logika.Hra;

/**
 * Příkaz {@code konec}: ukončí hru bez uložení. Není to výhra ani prohra.
 */
public class PrikazKonec implements IPrikaz {

    private final Hra hra;

    /**
     * @param hra hra, která se má ukončit
     */
    public PrikazKonec(Hra hra) {
        this.hra = hra;
    }

    /**
     * @param parametry žádné
     * @return hláška o ukončení hry
     */
    @Override
    public String provedPrikaz(String... parametry) {
        hra.setKonec(true);
        return "Hra ukončena. Nic se neukládá.";
    }

    @Override
    public String getNazev() {
        return "konec";
    }

    @Override
    public int getMaxParametru() {
        return 0;
    }
}
