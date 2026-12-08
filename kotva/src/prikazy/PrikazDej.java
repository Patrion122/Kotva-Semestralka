package prikazy;

import logika.HerniPlan;
import logika.Vec;
import prvky.Postava;

import java.util.Optional;

/**
 * Příkaz {@code dej <vec> <postava>}: nabídne věc z batohu postavě v aktuální místnosti.
 * <p>
 * Kontroly podle GDD v pořadí: neznámá postava, postava tu není, věc není v batohu.
 * Teprve potom rozhodne sama postava, jestli věc přijme ({@link Postava#prijmiVec}).
 */
public class PrikazDej implements IPrikaz {

    private final HerniPlan plan;

    /**
     * @param plan herní plán
     */
    public PrikazDej(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * @param parametry název věci a název postavy
     * @return replika postavy, nebo chybová hláška podle GDD
     */
    @Override
    public String provedPrikaz(String... parametry) {
        if (parametry.length == 0) {
            return "Co mám dát?";
        }
        if (parametry.length == 1) {
            return "Komu to mám dát?";
        }
        Optional<Postava> postava = PrikazMluv.najdiPostavu(plan, parametry[1]);
        if (postava.isEmpty()) {
            return "Takovou postavu tu nevidíš.";
        }
        if (postava.get().getProstor() != plan.getAktualniProstor()) {
            return postava.get().getHlaskaNeniTu();
        }
        Optional<Vec> vec = plan.getBatoh().najdi(parametry[0]);
        if (vec.isEmpty()) {
            return "To u sebe nemáš.";
        }
        return postava.get().prijmiVec(vec.get(), plan);
    }

    @Override
    public String getNazev() {
        return "dej";
    }

    @Override
    public int getMaxParametru() {
        return 2;
    }
}
