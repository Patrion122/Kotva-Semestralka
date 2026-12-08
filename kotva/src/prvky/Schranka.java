package prvky;

import logika.HerniPlan;
import logika.Prostor;

/**
 * Kovová schránka se vzorkem v laboratoři (kontejner).
 * <p>
 * Dokud zůstane zavřená, je vzorek stabilní. Její otevření hru okamžitě prohraje.
 */
public class Schranka extends Kontejner {

    /** Text prohry po otevření schránky. */
    public static final String TEXT_PROHRY =
            "Těsnění sykne. To, co mělo zůstat ve schránce, je v místnosti. Prohra.";

    /**
     * @param prostor prostor, ve kterém schránka stojí (laboratoř)
     */
    public Schranka(Prostor prostor) {
        super("schranka", prostor, "Tady žádná schránka není.");
    }

    /**
     * @param plan herní plán s aktuálním stavem hry
     * @return varování ze štítku schránky podle GDD
     */
    @Override
    public String prozkoumej(HerniPlan plan) {
        return "Kovová schránka, těsnění celé. Nápis: NEOTEVÍRAT. Vzorek je stabilní, dokud je schránka zavřená.";
    }

    /**
     * Otevře schránku a nastaví prohru. Hru pak ukončí příkaz {@code otevri}.
     *
     * @param plan herní plán s aktuálním stavem hry
     * @return text prohry podle GDD
     */
    @Override
    public String otevri(HerniPlan plan) {
        plan.setProhra(true);
        return TEXT_PROHRY;
    }
}
