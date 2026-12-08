package cz.vse.kotva.prikazy;

import cz.vse.kotva.logika.Batoh;
import cz.vse.kotva.logika.HerniPlan;
import cz.vse.kotva.logika.Vec;

import java.util.Optional;

/**
 * Příkaz {@code poloz <vec>}: přesune věc z batohu na konec řádku
 * {@code Na zemi leží} v aktuálním prostoru.
 */
public class PrikazPoloz implements IPrikaz {

    private final HerniPlan plan;

    /**
     * @param plan herní plán
     */
    public PrikazPoloz(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * @param parametry název věci
     * @return hláška o položení a dva řádky batohu, nebo chybová hláška
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co mám položit?";
        }
        Batoh batoh = plan.getBatoh();
        Optional<Vec> vec = batoh.odeber(parametry[0]);
        if (vec.isEmpty()) {
            return "To u sebe nemáš.";
        }
        plan.getAktualniProstor().polozVec(vec.get());
        return "Položil jsi " + vec.get().getTvar() + ".\n" + batoh.vypis();
    }

    @Override
    public String getNazev() {
        return "poloz";
    }

    @Override
    public int getMaxParametru() {
        return 1;
    }
}
