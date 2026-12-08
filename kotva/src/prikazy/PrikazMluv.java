package prikazy;

import logika.HerniPlan;
import prvky.Postava;

import java.util.Optional;

/**
 * Příkaz {@code mluv <postava>}: promluví s postavou, která stojí v aktuální místnosti.
 * <p>
 * Postavu hledá mezi rozšiřujícími prvky všech prostorů, takže umí rozlišit postavu,
 * která ve hře vůbec není ({@code Takovou postavu tu nevidíš.}), od postavy,
 * která stojí jinde ({@code Eva tu není.}).
 */
public class PrikazMluv implements IPrikaz {

    private final HerniPlan plan;

    /**
     * @param plan herní plán
     */
    public PrikazMluv(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * Najde postavu podle názvu kdekoli na stanici.
     *
     * @param plan  herní plán
     * @param nazev název postavy bez diakritiky
     * @return postava, nebo prázdný Optional, pokud taková postava ve hře není
     */
    static Optional<Postava> najdiPostavu(HerniPlan plan, String nazev) {
        return plan.getProstory().stream()
                .map(prostor -> prostor.getPrvek(nazev))
                .flatMap(Optional::stream)
                .filter(Postava.class::isInstance)
                .map(Postava.class::cast)
                .findFirst();
    }

    /**
     * @param parametry název postavy
     * @return replika postavy, nebo chybová hláška podle GDD
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "S kým mám mluvit?";
        }
        Optional<Postava> postava = najdiPostavu(plan, parametry[0]);
        if (postava.isEmpty()) {
            return "Takovou postavu tu nevidíš.";
        }
        if (postava.get().getProstor() != plan.getAktualniProstor()) {
            return postava.get().getHlaskaNeniTu();
        }
        return postava.get().mluv(plan);
    }

    @Override
    public String getNazev() {
        return "mluv";
    }

    @Override
    public int getMaxParametru() {
        return 1;
    }
}
