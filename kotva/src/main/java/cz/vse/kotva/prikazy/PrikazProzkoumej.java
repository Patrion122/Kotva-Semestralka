package cz.vse.kotva.prikazy;

import cz.vse.kotva.logika.HerniPlan;
import cz.vse.kotva.logika.Prostor;
import cz.vse.kotva.logika.Vec;
import cz.vse.kotva.prvky.RozsirujiciPrvek;

import java.util.Optional;

/**
 * Příkaz {@code prozkoumej [cil]}.
 * <p>
 * Bez parametru znovu vypíše aktuální místo, {@code prozkoumej batoh} vypíše batoh.
 * S parametrem platí první z pravidel podle GDD: přenosná věc v batohu nebo na zemi,
 * rozšiřující prvek v místnosti (rozvaděč, truhla, postava…), pevná věc v místnosti,
 * jinak {@code To tady nevidíš.}
 */
public class PrikazProzkoumej implements IPrikaz {

    private final HerniPlan plan;

    /**
     * @param plan herní plán
     */
    public PrikazProzkoumej(HerniPlan plan) {
        this.plan = plan;
    }

    /**
     * @param parametry nic, nebo název věci, prvku či {@code batoh}
     * @return popis podle GDD
     */
    @Override
    public String provedPrikaz(String... parametry) {
        Prostor prostor = plan.getAktualniProstor();
        if (parametry.length == 0) {
            return prostor.dlouhyPopis();
        }
        String nazev = parametry[0];
        if (nazev.equals("batoh")) {
            return plan.getBatoh().vypis();
        }

        Optional<Vec> prenosna = plan.getBatoh().najdi(nazev).or(() -> prostor.najdiVecNaZemi(nazev));
        if (prenosna.isPresent()) {
            return prenosna.get().getPopis();
        }
        Optional<RozsirujiciPrvek> prvek = prostor.getPrvek(nazev);
        if (prvek.isPresent()) {
            return prvek.get().prozkoumej(plan);
        }
        return prostor.getPevnaVec(nazev)
                .map(Vec::getPopis)
                .orElse("To tady nevidíš.");
    }

    @Override
    public String getNazev() {
        return "prozkoumej";
    }

    @Override
    public int getMaxParametru() {
        return 1;
    }
}
