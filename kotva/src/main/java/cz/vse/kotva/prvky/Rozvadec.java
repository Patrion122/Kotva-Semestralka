package cz.vse.kotva.prvky;

import cz.vse.kotva.logika.HerniPlan;
import cz.vse.kotva.logika.Prostor;
import cz.vse.kotva.logika.StavVeci;

/**
 * Rozvaděč ve strojovně (vlastní rozšiřující prvek).
 * <p>
 * Pojistka na začátku hry neexistuje. První prozkoumání rozvaděče ji položí
 * na zem strojovny, každé další už jen oznámí, že je rozvaděč prázdný.
 */
public class Rozvadec extends RozsirujiciPrvek {

    /**
     * @param prostor prostor, ve kterém rozvaděč je (strojovna)
     */
    public Rozvadec(Prostor prostor) {
        super("rozvadec", prostor);
    }

    /**
     * Při prvním prozkoumání vytvoří pojistku na zemi.
     *
     * @param plan herní plán s aktuálním stavem hry
     * @return text podle GDD
     */
    @Override
    public String prozkoumej(HerniPlan plan) {
        if (plan.getPojistkaStav() != StavVeci.NENI) {
            return "Rozvaděč je prázdný. Pojistka už v něm není.";
        }
        getProstor().polozVec(plan.getVec("pojistka"));
        plan.setPojistkaStav(StavVeci.ZEME);
        return "V rozvaděči chybí pojistka. Leží pod ním na zemi.";
    }
}
