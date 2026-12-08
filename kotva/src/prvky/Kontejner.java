package prvky;

import logika.HerniPlan;
import logika.Prostor;

/**
 * Společný předek kontejnerů, tedy rozšiřujících prvků, které jde otevřít
 * příkazem {@code otevri} ({@code Truhla}, {@code Schranka}).
 * <p>
 * Kontejner stojí v jednom prostoru. Když se ho hráč pokusí otevřít jinde,
 * hra vypíše hlášku {@link #getHlaskaMimoProstor()}.
 */
public abstract class Kontejner extends RozsirujiciPrvek {

    private final String hlaskaMimoProstor;

    /**
     * @param nazev             název bez diakritiky, jak ho hráč píše
     * @param prostor           prostor, ve kterém kontejner stojí
     * @param hlaskaMimoProstor hláška pro {@code otevri} v jiném prostoru
     */
    protected Kontejner(String nazev, Prostor prostor, String hlaskaMimoProstor) {
        super(nazev, prostor);
        this.hlaskaMimoProstor = hlaskaMimoProstor;
    }

    /**
     * @return hláška, kterou vypíše {@code otevri}, když hráč stojí jinde než u kontejneru
     */
    public String getHlaskaMimoProstor() {
        return hlaskaMimoProstor;
    }

    /**
     * Reakce na příkaz {@code otevri <kontejner>} v prostoru, kde kontejner stojí.
     * Smí změnit stav hry (otevřít truhlu, nastavit prohru…).
     *
     * @param plan herní plán s aktuálním stavem hry
     * @return text, který hra vypíše
     */
    public abstract String otevri(HerniPlan plan);
}
