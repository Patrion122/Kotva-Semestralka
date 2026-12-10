package prikazy;

import logika.HerniPlan;

/**
 * Příkaz {@code cesta}: vypíše všechny sousední místnosti, do kterých vedou
 * východy z aktuální místnosti (včetně zamčených).
 * Stav hry nemění.
 */
public class PrikazCesta implements IPrikaz {

    private final HerniPlan plan;

    /**
     * @param plan herní plán
     */
    public PrikazCesta(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * @param parametry žádné
     * @return seznam sousedních místností
     */
    @Override
    public String provedPrikaz(String... parametry) {
        return "Odsud můžeš jít do: " + String.join(", ", plan.getAktualniProstor().getVychody().keySet()) + ".";
    }

    @Override
    public String getNazev() {
        return "cesta";
    }

    @Override
    public int getMaxParametru() {
        return 0;
    }
}
