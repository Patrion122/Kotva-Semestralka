package cz.vse.kotva.prikazy;

import cz.vse.kotva.logika.HerniPlan;
import cz.vse.kotva.logika.Prostor;

import java.util.Optional;

/**
 * Příkaz {@code jdi <mistnost>}: přesune hráče do sousedního prostoru,
 * pokud přechod není zamčený.
 */
public class PrikazJdi implements IPrikaz {

    private final HerniPlan plan;

    /**
     * @param plan herní plán
     */
    public PrikazJdi(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * @param parametry název cílového prostoru
     * @return výpis nového místa, nebo chybová hláška
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Zadej, kam mám jít.";
        }
        Optional<Prostor> cil = plan.getAktualniProstor().getVychod(parametry[0]);
        if (cil.isEmpty()) {
            return "Tam se odsud nedá jít.";
        }
        Optional<String> zamceno = plan.getDuvodZamceni(cil.get());
        if (zamceno.isPresent()) {
            return zamceno.get();
        }
        plan.setAktualniProstor(cil.get());
        return cil.get().dlouhyPopis();
    }

    @Override
    public String getNazev() {
        return "jdi";
    }

    @Override
    public int getMaxParametru() {
        return 1;
    }
}
